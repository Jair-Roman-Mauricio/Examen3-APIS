package com.demo.sunat.service;

import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import java.util.List;

public interface SunatService {
    CompanyResponse consultarRucYGuardar(String ruc);

    List<ConsultaResponse> obtenerHistorialPorRuc(String ruc);
}
