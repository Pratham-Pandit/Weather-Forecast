# Weather Forecast Application (Spring Boot)

Simple Weather Forecast application using Spring Boot and Thymeleaf that fetches real-time weather and a 5-day forecast from OpenWeatherMap.

## Features
- Fetch current temperature, humidity, and description for a city
- Display 5-day forecast (3-hour intervals)
- Small in-memory cache to reduce API calls

## Requirements
- Java 17+
- Maven
- OpenWeatherMap API key (free signup)

## Setup
1. Clone the repo
2. Set your API key in `src/main/resources/application.properties`:
   `openweathermap.apikey=YOUR_KEY`
3. Run:
```bash
mvn spring-boot:run
