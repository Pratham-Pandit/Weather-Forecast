package main.java.com.example.service;

import com.example.weather.dto.CurrentWeatherDto;
import com.example.weather.dto.ForecastDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Small service that fetches current weather and 5-day forecast from
 * OpenWeatherMap.
 * Uses RestTemplate to keep things simple.
 */
@Service
public class WeatherService {

    private final RestTemplate rest;
    private final String apiKey;
    private final String currentUrl;
    private final String forecastUrl;

    public WeatherService(RestTemplate rest,
            @Value("${openweathermap.apikey}") String apiKey,
            @Value("${openweathermap.current-url:https://api.openweathermap.org/data/2.5/weather}") String currentUrl,
            @Value("${openweathermap.forecast-url:https://api.openweathermap.org/data/2.5/forecast}") String forecastUrl) {
        this.rest = rest;
        this.apiKey = apiKey;
        this.currentUrl = currentUrl;
        this.forecastUrl = forecastUrl;
    }

    public CurrentWeatherDto getCurrentByCity(String city) {
        URI uri = UriComponentsBuilder.fromHttpUrl(currentUrl)
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .build().toUri();
        return rest.getForObject(uri, CurrentWeatherDto.class);
    }

    public ForecastDto getForecastByCity(String city) {
        URI uri = UriComponentsBuilder.fromHttpUrl(forecastUrl)
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .build().toUri();
        return rest.getForObject(uri, ForecastDto.class);
    }
}
