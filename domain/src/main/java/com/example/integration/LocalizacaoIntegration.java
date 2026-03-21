package com.example.integration;

import com.example.entity.Localizacao;

public interface LocalizacaoIntegration {
    Localizacao tempoLocal(Double latitude, Double longitude);
}
