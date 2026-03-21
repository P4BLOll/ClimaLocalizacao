package com.example.controller.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LocalizacaoRequest(
        Double latitude,
        Double longitude
) {

    }
