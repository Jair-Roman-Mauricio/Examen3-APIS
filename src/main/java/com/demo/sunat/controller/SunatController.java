package com.demo.sunat.controller;

import com.demo.sunat.dto.CompanyResponse;
import com.demo.sunat.dto.ConsultaResponse;
import com.demo.sunat.service.SunatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sunat/ruc")
public class SunatController {

    private final SunatService sunatService;

    public SunatController(SunatService sunatService) {
        this.sunatService = sunatService;
    }

    @GetMapping("/{ruc}")
    public ResponseEntity<CompanyResponse> consultarRuc(@PathVariable String ruc) {
        CompanyResponse response = sunatService.consultarRucYGuardar(ruc);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{ruc}/consultas")
    public ResponseEntity<List<ConsultaResponse>> historialConsultas(@PathVariable String ruc) {
        List<ConsultaResponse> response = sunatService.obtenerHistorialPorRuc(ruc);
        return ResponseEntity.ok(response);
    }
}
