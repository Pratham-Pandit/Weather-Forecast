package main.java.com.example.weather.service;

import com.example.weather.dto.CurrentWeatherDto;
import com.example.weather.dto.ForecastDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WeatherService fetches current weather & forecast from OpenWeatherMap.
 * Caches responses per city for a short TTL to reduce API usage.
 */
@Service
public class WeatherService {

    private final RestTemplate rest;
    private final String apiKey;
    private final String currentUrl;
    private final String forecastUrl;

    // simple cache structure
    private record Cached<T>(T value, Instant expiresAt) {
    }

    private final Map<String, Cached<CurrentWeatherDto>> currentCache = new ConcurrentHashMap<>();
    private final Map<String, Cached<ForecastDto>> forecastCache = new ConcurrentHashMap<>();

    // TTL (seconds) for cache — 300s = 5 minutes
    private final long ttlSeconds;

    public WeatherService(RestTemplate rest,
            @Value("${openweathermap.apikey}") String apiKey,
            @Value("${openweathermap.current-url:https://api.openweathermap.org/data/2.5/weather}") String currentUrl,
            @Value("${openweathermap.forecast-url:https://api.openweathermap.org/data/2.5/forecast}") String forecastUrl,
            @Value("${weather.cache.ttl-seconds:300}") long ttlSeconds) {
        this.rest = rest;
        this.apiKey = apiKey;
        this.currentUrl = currentUrl;
        this.forecastUrl = forecastUrl;
        this.ttlSeconds = ttlSeconds;
    }

    public CurrentWeatherDto getCurrentByCity(String city) {
        String key = city.toLowerCase().trim();
        Cached<CurrentWeatherDto> c = currentCache.get(key);
        if (c != null && Instant.now().isBefore(c.expiresAt())) {
            return c.value();
        }

        URI uri = UriComponentsBuilder.fromHttpUrl(currentUrl)
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .build().toUri();
        CurrentWeatherDto result = rest.getForObject(uri, CurrentWeatherDto.class);
        if (result != null) {
            currentCache.put(key, new Cached<>(result, Instant.now().plusSeconds(ttlSeconds)));
        }
        return result;
    }

    public ForecastDto getForecastByCity(String city) {
        String key = city.toLowerCase().trim();
        Cached<ForecastDto> c = forecastCache.get(key);
        if (c != null && Instant.now().isBefore(c.expiresAt())) {
            return c.value();
        }

        URI uri = UriComponentsBuilder.fromHttpUrl(forecastUrl)
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", "metric")
                .build().toUri();
        ForecastDto result = rest.getForObject(uri, ForecastDto.class);
        if (result != null) {
            forecastCache.put(key, new Cached<>(result, Instant.now().plusSeconds(ttlSeconds)));
        }
        return result;
    }
}
