package com.example.integration.dto.request;

public record LocalizacaoRequest(
        Double latitude,
        Double longitude,
        String data_hora,
        Double temperaturaDia,
        String UnidadeTemperaturaDia,
        Double vento,
        String UnidadeVento
        current_weather_units current_weather_units
) {

}
