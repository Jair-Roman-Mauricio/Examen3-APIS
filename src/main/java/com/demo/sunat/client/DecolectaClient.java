package com.demo.sunat.client;

import com.demo.sunat.dto.SunatRucResponse;
import com.demo.sunat.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "decolectaClient", url = "https://api.decolecta.com", configuration = { FeignConfig.class,
        FeignErrorDecoder.class })
public interface DecolectaClient {

    @GetMapping("/v1/sunat/ruc")
    SunatRucResponse consultarRuc(@RequestParam("numero") String numero);

}
