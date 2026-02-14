# practice-weather-dashboard-noah-b

**Instructions**

You're building a morning routine app that helps users plan their day by showing current weather conditions for their city using a free weather API. Build a Java console application that fetches real weather data and displays a simple dashboard.

**Core Features:**

1. Current Weather - Get current conditions for a specific city
2. Weather Summary - Display temperature, description, and humidity in a user-friendly format
3. Multiple Cities - Allow user to check weather for 2-3 different cities
4. Simple Menu - Console menu to choose which city to check

**Technical Specs**
* Use [OpenWeatherMap API](https://openweathermap.org/api) (free)

**Local Setup**
* Fork and clone the repo to your local machine
* If you don't already have one, create an account on [OpenWeatherMap](https://openweathermap.org/)
* Create an API key
* Inside root, create a file called `secrets.properties`
* Add this text to `secrets.properties`: `weather.api.key=your-key-here`
* Check `.gitignore`. If it doesn't contain `secrets.properties`, add `secrets.properties`
* Open `src/main/java/com.example.WeatherDashboard/WeatherDashboardApplication` to initiate the application
* Use the console to interact with the app