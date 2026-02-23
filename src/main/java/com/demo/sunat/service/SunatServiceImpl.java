package com.demo.sunat.service;

import com.demo.sunat.client.DecolectaClient;
import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.entity.Consulta;
import com.demo.sunat.enums.ResultadoConsulta;
import com.demo.sunat.exception.ProviderApiException;
import com.demo.sunat.exception.RucValidationException;
import com.demo.sunat.mapper.SunatMapper;
import com.demo.sunat.repository.CompanyRepository;
import com.demo.sunat.repository.ConsultaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SunatServiceImpl implements SunatService {

    private final DecolectaClient decolectaClient;
    private final CompanyRepository companyRepository;
    private final ConsultaRepository consultaRepository;
    private final SunatMapper sunatMapper;

    public SunatServiceImpl(DecolectaClient decolectaClient,
            CompanyRepository companyRepository,
            ConsultaRepository consultaRepository,
            SunatMapper sunatMapper) {
        this.decolectaClient = decolectaClient;
        this.companyRepository = companyRepository;
        this.consultaRepository = consultaRepository;
        this.sunatMapper = sunatMapper;
    }

    @Override
    @Transactional
    public CompanyResponse consultarRucYGuardar(String ruc) {
        validarRuc(ruc);

        Optional<Company> optionalCompany = companyRepository.findByRuc(ruc);

        if (optionalCompany.isPresent()) {
            Company existingCompany = optionalCompany.get();
            if (existingCompany.getCreatedAt().isAfter(LocalDateTime.now().minusMinutes(10))) {
                return registrarConsultaExitosa(existingCompany, ruc, 200);
            }
        }

        try {
            SunatRucResponse response = decolectaClient.consultarRuc(ruc);
            Company company;

            if (optionalCompany.isPresent()) {
                company = optionalCompany.get();
                sunatMapper.updateEntity(company, response);
            } else {
                company = sunatMapper.toEntity(response);
            }

            company = companyRepository.save(company);
            return registrarConsultaExitosa(company, ruc, 200);

        } catch (ProviderApiException e) {
            registrarConsultaFallida(ruc, e.getMessage(), e.getStatusCode());
            throw e;
        } catch (Exception e) {
            registrarConsultaFallida(ruc, "Error inesperado", 500);
            throw e;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConsultaResponse> obtenerHistorialPorRuc(String ruc) {
        validarRuc(ruc);
        return consultaRepository.findByRucConsultadoOrderByCreatedAtDesc(ruc)
                .stream()
                .map(sunatMapper::toResponse)
                .collect(Collectors.toList());
    }

    private void validarRuc(String ruc) {
        if (ruc == null || !ruc.matches("\\d{11}")) {
            throw new RucValidationException("RUC debe tener exactamente 11 dígitos");
        }
    }

    private CompanyResponse registrarConsultaExitosa(Company company, String ruc, Integer statusCode) {
        Consulta consulta = new Consulta();
        consulta.setRucConsultado(ruc);
        consulta.setResultado(ResultadoConsulta.SUCCESS);
        consulta.setProviderStatusCode(statusCode);
        consulta.setCompany(company);

        consultaRepository.save(consulta);

        List<Consulta> historial = consultaRepository.findByRucConsultadoOrderByCreatedAtDesc(ruc);
        return sunatMapper.toResponse(company, historial);
    }

    private void registrarConsultaFallida(String ruc, String message, Integer statusCode) {
        Consulta consulta = new Consulta();
        consulta.setRucConsultado(ruc);
        consulta.setResultado(ResultadoConsulta.ERROR);
        consulta.setProviderStatusCode(statusCode);
        consulta.setMensajeError(message);

        consultaRepository.save(consulta);
    }
}
