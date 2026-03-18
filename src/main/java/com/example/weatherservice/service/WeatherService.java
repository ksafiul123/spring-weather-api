package com.example.weatherservice.service;

import com.example.weatherservice.dto.WeatherApiResponse;
import com.example.weatherservice.dto.WeatherResponse;
import com.example.weatherservice.exception.CityNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Service
public class WeatherService {

    @Value("${weatherapi.key}")
    private String apiKey;

    @Value("${weatherapi.base-url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getWeather(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City name must not be empty.");
        }

        URI uri = UriComponentsBuilder
                .fromUriString(baseUrl + "/current.json")
                .queryParam("key", apiKey)
                .queryParam("q", city)
                .queryParam("aqi", "no")
                .build()
                .toUri();

        try {
            WeatherApiResponse apiResponse = restTemplate.getForObject(uri, WeatherApiResponse.class);

            if (apiResponse == null || apiResponse.getLocation() == null || apiResponse.getCurrent() == null) {
                throw new CityNotFoundException(city);
            }

            return WeatherResponse.builder()
                    .city(apiResponse.getLocation().getName())
                    .country(apiResponse.getLocation().getCountry())
                    .latitude(apiResponse.getLocation().getLat())
                    .longitude(apiResponse.getLocation().getLon())
                    .temperatureCelsius(apiResponse.getCurrent().getTempC())
                    .windKph(apiResponse.getCurrent().getWindKph())
                    .humidity(apiResponse.getCurrent().getHumidity())
                    .build();

        } catch (HttpClientErrorException.BadRequest | HttpClientErrorException.NotFound ex) {
            throw new CityNotFoundException(city);
        }
    }
}