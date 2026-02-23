package com.demo.sunat.client;

import com.demo.sunat.dto.ProviderErrorResponse;
import com.demo.sunat.exception.ProviderApiException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.stereotype.Component;

import java.io.InputStream;

@Component
public class FeignErrorDecoder implements ErrorDecoder {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Exception decode(String methodKey, Response response) {
        String message = "Error desconocido del proveedor";
        try (InputStream bodyIs = response.body().asInputStream()) {
            ProviderErrorResponse errorResponse = objectMapper.readValue(bodyIs, ProviderErrorResponse.class);
            if (errorResponse.message() != null) {
                message = errorResponse.message();
            }
        } catch (Exception e) {

            if (response.status() == 401) {
                message = "No autorizado por el proveedor (Token inválido o expirado)";
            } else if (response.status() >= 500) {
                message = "Error interno en el servidor del proveedor";
            }
        }

        return new ProviderApiException(response.status(), message);
    }
}
