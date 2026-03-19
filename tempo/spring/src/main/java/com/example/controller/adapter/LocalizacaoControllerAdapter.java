package com.example.controller.adapter;

import com.example.entity.Localizacao;
import com.example.integration.dto.request.LocalizacaoRequest;
import com.example.integration.dto.response.LocalizacaoResponse;

import java.util.UUID;

public class LocalizacaoControllerAdapter {
    private LocalizacaoControllerAdapter(){}
        public static Localizacao castRequest(LocalizacaoRequest request) {
            return new Localizacao(
                    UUID.randomUUID().toString(),
                    request.latitude(),
                    request.longitude(),
                    request.data_hora(),
                    request.temperaturaDia(),
                    request.unitempdia(),
                    request.vento(),
                    request.univento());
        }

        public static LocalizacaoResponse castResponse(Localizacao localizacao) {
            return new LocalizacaoResponse(
                    localizacao.latitude(),
                    localizacao.longitude(),
                    localizacao.data_hora(),
                    localizacao.temperaturaDia(),
                    localizacao.unitempdia(),
                    localizacao.vento(),
                    localizacao.univento());

        }
    }

