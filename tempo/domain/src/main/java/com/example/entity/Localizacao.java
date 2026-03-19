package com.example.entity;

public record Localizacao(
        String string, Double latitude,
        Double longitude,
        String data_hora,
        Double temperaturaDia,
        String unitempdia,
        Double vento,
        String univento
) {

}
