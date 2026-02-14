package com.example.WeatherDashboard;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Scanner;

@Component
@PropertySource("file:secrets.properties") // check project root for secrets.properties
public class WeatherApp implements CommandLineRunner {

    // inject value from secrets.properties
    @Value("${weather.api.key}")
    private String apikey;

    boolean running = true;
    ArrayList<String> cities = new ArrayList<>();
    RestTemplate restTemplate = new RestTemplate();
    Scanner scanner = new Scanner(System.in);

    @Override
    public void run(String... args) {
        System.out.println("Welcome to the weather dashboard!");

        while (running) {
            System.out.println("");
            System.out.println("What would you like to do?");
            System.out.println("(1): ADD a city to list");
            System.out.println("(2): REMOVE a city from list");
            System.out.println("(3): VIEW conditions for cities in list");
            System.out.println("(4): EXIT program");

            int userInput = scanner.nextInt();
            scanner.nextLine();

            switch (userInput) {
                case 1:
                    if (cities.size() < 3) {
                        System.out.println("Name a city to ADD: ");
                        String cityInput = scanner.nextLine();
                        cities.add(cityInput);
                        System.out.println(cityInput + " added to list.");
                    } else {
                        System.out.println("Exceeded 3 city maximum. Returning to main menu...");
                    }
                    break;
                case 2:
                    System.out.println("Name a city to REMOVE: ");
                    String cityInput = scanner.nextLine();
                    if (cities.contains(cityInput)) {
                        cities.remove(cityInput);
                        System.out.println(cityInput + " removed from list.");
                    } else {
                        System.out.println("City not recognized. Returning to main menu...");
                    }
                    break;
                case 3:

                    for (String city : cities) {
                        String url = "https://api.openweathermap.org/data/2.5/weather?q={cityName}&appid={apikey}&units=imperial";
                        WeatherResponse data = restTemplate.getForObject(url, WeatherResponse.class, city, apikey);

                        double temp = data.main.temp;
                        int humidity = data.main.humidity;
                        String description = data.weather.get(0).description;

                        System.out.println("Weather for: " + city);
                        System.out.println("Temperature: " + temp);
                        System.out.println("Humidity: " + humidity);
                        System.out.println("Description: " + description);
                        System.out.println("-----");
                    }
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    running = false;
                    break;
            }
        }
    }

}
