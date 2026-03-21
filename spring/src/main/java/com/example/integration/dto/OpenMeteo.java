package com.example.integration.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OpenMeteo(
        Double latitude,
        Double longitude,
        Double generationtime_ms,
        Integer utc_offset_seconds,
        String timezone,
        String timezone_abbreviation,
        int elevation,
        @JsonProperty("current_weather") CurrentWeather currentWeather,
        @JsonProperty("current_weather_units") CurrentWeatherUnits currentWeatherUnits
) {}