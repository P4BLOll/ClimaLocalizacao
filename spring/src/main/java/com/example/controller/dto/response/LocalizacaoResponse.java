package com.example.controller.dto.response;

import com.example.integration.dto.CurrentWeather;
import com.example.integration.dto.CurrentWeatherUnits;

public record LocalizacaoResponse(
        String id,
        Double latitude,
        Double longitude,
        String timeZone,
        String dataHora,
        Double temperaturaDia,
        String uniTempDia,
        Double vento,
        String uniVento
) {
}


