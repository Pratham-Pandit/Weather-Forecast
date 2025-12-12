package main.java.com.example.weather.controller;

import com.example.weather.dto.CurrentWeatherDto;
import com.example.weather.dto.ForecastDto;
import com.example.weather.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @PostMapping("/search")
    public String search(@RequestParam String city, Model model) {
        try {
            CurrentWeatherDto current = service.getCurrentByCity(city);
            ForecastDto forecast = service.getForecastByCity(city);

            model.addAttribute("city", current != null ? current.name : city);
            model.addAttribute("current", current);
            model.addAttribute("forecast", forecast);
            model.addAttribute("error", null);
        } catch (Exception ex) {
            model.addAttribute("error", "Could not fetch data for \"" + city + "\". Check city name and API key.");
        }
        return "weather/result";
    }
}
