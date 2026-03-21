package com.example.entity;

public record Localizacao(
        String id,
        Double latitude,
        Double longitude,
        String timeZone,
        String dataHora,
        Double temperaturaDia,
        String uniTempDia,
        Double vento,
        String uniVento)
{
}