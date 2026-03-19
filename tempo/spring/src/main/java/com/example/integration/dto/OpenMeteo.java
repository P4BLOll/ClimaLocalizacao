package com.example.integration.dto;

public record OpenMeteo(
        Double latitude,
        Double longitude,
        String time,
        Double tempDia,
        String uniTempDia,
        Double vento,
        String uniVento
) {

}
