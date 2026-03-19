package com.example.integration.externo;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ViaCep",
        url = "https://api.open-meteo.com/")
public interface Feign {
    @GetMapping("/v1/forecast?latitude={latitude}&longitude={longitude}&current_weather=true")
    String tempoLocal(@PathVariable("latitude") Double latitude, @PathVariable("longitude") Double longitude);

}
