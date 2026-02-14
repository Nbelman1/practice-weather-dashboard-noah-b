package com.example.WeatherDashboard;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true) // ignore properties in response that are not defined here
public class WeatherResponse {
    public MainData main; // access data inside "main" array
    public List<Weather> weather; // access data in "weather" array

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainData {
        public double temp;
        public int humidity;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Weather {
        public String description;
    }

}


