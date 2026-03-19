package com.example.integration.dto.response;

public record LocalizacaoResponse(
        Double latitude,
        Double longitude,
        String data_hora,
        Double temperaturaDia,
        String UnidadeTemperaturaDia,
        Double vento,
        String UnidadeVento
) {
}
