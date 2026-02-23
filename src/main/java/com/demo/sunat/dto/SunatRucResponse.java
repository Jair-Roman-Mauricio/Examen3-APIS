package com.demo.sunat.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record SunatRucResponse(
                String razon_social,
                String numero_documento,
                String estado,
                String condicion,
                String direccion,
                String ubigeo,
                String departamento,
                String provincia,
                String distrito,
                boolean es_agente_retencion,
                boolean es_buen_contribuyente

) {
}
