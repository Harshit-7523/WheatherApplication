# WeatherApplication – In-Memory Cache with Scheduled Refresh

## Description
This Spring Boot application provides a REST API to store and retrieve city weather data. It uses an in-memory cache to serve frequent requests efficiently and incorporates a scheduler that refreshes the cache every 5 seconds.

## Features
- **POST `/wheather`** – Add weather data for a city.
- **GET `/wheather/{id}`** – Retrieve weather data by city ID.
- **Cache-first approach** – If data exists in cache, serve from cache; otherwise fetch from the database and store in cache.
- **Scheduler** – Every 5 seconds, clears and reloads the entire cache from the database using Spring’s scheduling capabilities.

## Technologies & Requirements
- **Java 17** (or your JDK version)
- **Spring Boot** (including Spring Data JPA and scheduling support)
- **Maven** (use `./mvnw` for convenience)
- **Database**: H2 (in-memory) or MySQL (configure as needed)

## Installation & Running
Clone the project and run locally:


The application will run on http://localhost:8080.

1. Add Weather Data
 POST http://localhost:8080/wheather
{
  "cityId": 1,
  "cityname": "Varanasi",
  "temp": 35
}
2. Get Weather Data
   Project Structure
src/
 ├── entity/
 │    └── wheather.java
 ├── repo/
 │    └── wheatherrepo.java
 ├── cache/
 │    └── wheathercache.java
 ├── service/
 │    ├── wheatherservice.java
 │    └── wheatherserviceImpl.java
 ├── controller/
 │    └── wheathercontroller.java
 ├── scheduler/
 │    └── cachescheduler.java
 └── WeatherApplication.java (Main class)

How It Works 
On application startup, the cache is initialized with all existing data from the database via @PostConstruct.
For each GET request:

Checks if the city data exists in cache → returns cached data if available.
If not, retrieves data from the database, stores it in the cache, and then returns it.

Every 5 seconds, the scheduler clears the entire cache and reloads data from the database to keep cache fresh.
