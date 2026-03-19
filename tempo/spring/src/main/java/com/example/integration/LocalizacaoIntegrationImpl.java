package com.example.integration;

import org.springframework.stereotype.Component;

import com.example.entity.Localizacao;

@Component
public class LocalizacaoIntegrationImpl implements LocalizacaoIntegration {

    @Override
    public Localizacao tempoLocal(Long latitude, Long longitude){
        System.out.println("BUSCANDO ENDERECO");
        return null;
    }
}
