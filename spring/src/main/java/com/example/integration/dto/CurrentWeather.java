package com.example.integration.dto;

public record CurrentWeather(
    String time,
    int interval,
    Double temperature,
    int windspeed,
    int winddirection,
    int is_day,
    int weathercode
){}


