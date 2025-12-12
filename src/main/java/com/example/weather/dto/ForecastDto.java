package main.java.com.example.weather.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.Map;

/**
 * Partial DTO for 5-day/3-hour forecast response.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ForecastDto {
    public String cod;
    public int cnt;
    public Map<String, Object> city; // contains name, country
    public List<Map<String, Object>> list; // each entry has dt, main, weather, etc.

    // public fields used by Jackson
}
