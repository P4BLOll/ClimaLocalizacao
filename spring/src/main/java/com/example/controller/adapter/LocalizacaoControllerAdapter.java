package com.example.controller.adapter;

import com.example.entity.Localizacao;
import com.example.controller.dto.request.LocalizacaoRequest;
import com.example.controller.dto.response.LocalizacaoResponse;

import java.util.UUID;

public class LocalizacaoControllerAdapter {
    private LocalizacaoControllerAdapter(){}
        public static LocalizacaoResponse castResponse(Localizacao localizacao) {
            return new LocalizacaoResponse(
                    localizacao.id(),
                    localizacao.latitude(),
                    localizacao.longitude(),
                    localizacao.timeZone(),
                    localizacao.dataHora(),
                    localizacao.temperaturaDia(),
                    localizacao.uniTempDia(),
                    localizacao.vento(),
                    localizacao.uniVento());

        }
    }

