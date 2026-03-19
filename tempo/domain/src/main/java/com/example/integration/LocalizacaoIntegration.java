package com.example.integration;

import com.example.entity.Localizacao;

public interface LocalizacaoIntegration {
    Localizacao tempoLocal(Long latitude, Long longitude);
}
