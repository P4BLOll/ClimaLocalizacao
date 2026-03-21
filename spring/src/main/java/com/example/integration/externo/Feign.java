package com.example.integration.externo;

import com.example.integration.dto.OpenMeteo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ViaCep",
        url = "https://api.open-meteo.com/")
public interface Feign {
    @GetMapping("/v1/forecast?latitude={latitude}&longitude={longitude}&current_weather=true")
    OpenMeteo tempoLocal(@PathVariable("latitude") Double latitude, @PathVariable("longitude") Double longitude);
}
