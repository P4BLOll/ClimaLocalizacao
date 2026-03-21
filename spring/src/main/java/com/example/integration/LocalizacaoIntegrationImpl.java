package com.example.integration;

import com.example.integration.dto.OpenMeteo;
import com.example.integration.externo.Feign;
import org.springframework.stereotype.Component;

import com.example.entity.Localizacao;

import java.util.UUID;

@Component
public class LocalizacaoIntegrationImpl implements LocalizacaoIntegration {

    private final Feign feign;

    public LocalizacaoIntegrationImpl(Feign feign){
        this.feign = feign;
    }

    @Override
    public Localizacao tempoLocal(Double latitude, Double longitude){
        OpenMeteo resposta = feign.tempoLocal(latitude, longitude);
        return new Localizacao(
                UUID.randomUUID().toString(),
                resposta.latitude(),
                resposta.longitude(),
                resposta.timezone(),
                resposta.currentWeather().time(),
                resposta.currentWeather().temperature(),
                resposta.currentWeatherUnits().temperature(),
                (double) resposta.currentWeather().windspeed(),
                resposta.currentWeatherUnits().windspeed()
        );
    }
}
