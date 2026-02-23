package com.demo.sunat.mapper;

import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.entity.Company;
import com.demo.sunat.entity.Consulta;
import com.demo.sunat.enums.CondicionDomicilio;
import com.demo.sunat.enums.EstadoContribuyente;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SunatMapper {

    public Company toEntity(SunatRucResponse response) {
        Company company = new Company();
        company.setRuc(response.numero_documento());
        company.setRazonSocial(response.razon_social());
        company.setEstado(EstadoContribuyente.fromValue(response.estado()));
        company.setCondicion(CondicionDomicilio.fromValue(response.condicion()));
        company.setDireccion(response.direccion());
        company.setUbigeo(response.ubigeo());
        company.setDepartamento(response.departamento());
        company.setProvincia(response.provincia());
        company.setDistrito(response.distrito());
        company.setEsAgenteRetencion(response.es_agente_retencion());
        company.setEsBuenContribuyente(response.es_buen_contribuyente());
        return company;
    }

    public void updateEntity(Company company, SunatRucResponse response) {
        company.setRazonSocial(response.razon_social());
        company.setEstado(EstadoContribuyente.fromValue(response.estado()));
        company.setCondicion(CondicionDomicilio.fromValue(response.condicion()));
        company.setDireccion(response.direccion());
        company.setUbigeo(response.ubigeo());
        company.setDepartamento(response.departamento());
        company.setProvincia(response.provincia());
        company.setDistrito(response.distrito());
        company.setEsAgenteRetencion(response.es_agente_retencion());
        company.setEsBuenContribuyente(response.es_buen_contribuyente());
    }

    public CompanyResponse toResponse(Company company, List<Consulta> historial) {
        List<ConsultaResponse> historialResponse = historial.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());

        return new CompanyResponse(
                company.getRuc(),
                company.getRazonSocial(),
                company.getEstado(),
                company.getCondicion(),
                company.getDireccion(),
                company.getUbigeo(),
                company.getDepartamento(),
                company.getProvincia(),
                company.getDistrito(),
                company.isEsAgenteRetencion(),
                company.isEsBuenContribuyente(),
                company.getCreatedAt(),
                historialResponse);
    }

    public ConsultaResponse toResponse(Consulta consulta) {
        return new ConsultaResponse(
                consulta.getId(),
                consulta.getRucConsultado(),
                consulta.getResultado(),
                consulta.getMensajeError(),
                consulta.getProviderStatusCode(),
                consulta.getCreatedAt());
    }
}
