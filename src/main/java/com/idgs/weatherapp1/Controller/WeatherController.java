package com.idgs.weatherapp1.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    // Dependency Injection (constructor injection is preferred)
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{county}")
    public ResponseEntity<WeatherResponse> getWeatherByCounty(@PathVariable String county) {
        WeatherResponse weatherData = weatherService.getWeatherData(county);

        if (weatherData != null) {
            return ResponseEntity.ok(weatherData);
        } else {
            // Return a 404 or another appropriate error status
            return ResponseEntity.notFound().build();
        }
    }
}