package com.example.weather.controller;

import com.example.weather.model.WeatherData;
import com.example.weather.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @PostMapping
    public WeatherData getWeather(@RequestBody Map<String, String> request) {
        String pincode = request.get("pincode");
        LocalDate date = LocalDate.parse(request.get("for_date"));
        return weatherService.getWeather(pincode, date);
    }
}
