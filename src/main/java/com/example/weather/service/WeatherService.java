package com.example.weather.service;

import com.example.weather.model.PincodeLocation;
import com.example.weather.model.WeatherData;
import com.example.weather.repository.PincodeLocationRepository;
import com.example.weather.repository.WeatherDataRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.Map;

@Service
public class WeatherService {

    private final WeatherDataRepository weatherRepo;
    private final PincodeLocationRepository locationRepo;
    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    private static final String GEO_URL =
            "https://api.openweathermap.org/geo/1.0/zip?zip={zip},in&appid={key}";

    private static final String WEATHER_URL =
            "https://api.openweathermap.org/data/2.5/weather?lat={lat}&lon={lon}&appid={key}&units=metric";

    public WeatherService(
            WeatherDataRepository weatherRepo,
            PincodeLocationRepository locationRepo,
            RestTemplate restTemplate
    ) {
        this.weatherRepo = weatherRepo;
        this.locationRepo = locationRepo;
        this.restTemplate = restTemplate;
    }

    public WeatherData getWeather(String pincode, LocalDate date) {
        return weatherRepo.findByPincodeAndWeatherDate(pincode, date)
                .orElseGet(() -> fetchAndSaveWeather(pincode, date));
    }

    private WeatherData fetchAndSaveWeather(String pincode, LocalDate date) {

        PincodeLocation location = locationRepo.findByPincode(pincode)
                .orElseGet(() -> fetchAndSaveLocation(pincode));

        Map weatherResponse = restTemplate.getForObject(
                WEATHER_URL,
                Map.class,
                location.getLatitude(),
                location.getLongitude(),
                apiKey
        );

        Map main = (Map) weatherResponse.get("main");
        Map weather = ((java.util.List<Map>) weatherResponse.get("weather")).get(0);

        WeatherData data = new WeatherData();
        data.setPincode(pincode);
        data.setWeatherDate(date);
        data.setTemperature(((Number) main.get("temp")).doubleValue());
        data.setHumidity(((Number) main.get("humidity")).intValue());
        data.setPressure(((Number) main.get("pressure")).intValue());
        data.setDescription(weather.get("description").toString());

        return weatherRepo.save(data);
    }

    private PincodeLocation fetchAndSaveLocation(String pincode) {

        Map geoResponse = restTemplate.getForObject(
                GEO_URL,
                Map.class,
                pincode,
                apiKey
        );

        Double lat = ((Number) geoResponse.get("lat")).doubleValue();
        Double lon = ((Number) geoResponse.get("lon")).doubleValue();

        PincodeLocation location = new PincodeLocation();
        location.setPincode(pincode);
        location.setLatitude(lat);
        location.setLongitude(lon);

        return locationRepo.save(location);
    }
}
