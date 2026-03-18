package com.example.weatherservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WeatherResponse {
    private double latitude;
    private double longitude;
    private double temperatureCelsius;
    private double windKph;
    private int humidity;
    private String city;
    private String country;
}