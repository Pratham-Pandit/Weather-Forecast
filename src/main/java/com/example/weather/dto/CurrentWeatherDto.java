package main.java.com.example.weather.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

/**
 * Partial DTO mapping for OpenWeatherMap current weather JSON.
 * Only the fields we need are mapped.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class CurrentWeatherDto {

    public Map<String, Object> coord;
    public List<Map<String, Object>> weather;
    public String base;
    public Map<String, Object> main; // contains temp, humidity, etc.
    public Map<String, Object> wind;
    public String name;
    public long dt;

    // getters and setters (public fields are fine for Jackson; add methods if you
    // prefer)
}
