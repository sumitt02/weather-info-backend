#Weather Information Backend API

This project is a Spring Boot backend application that provides weather information for a given Indian pincode and date.
The application fetches geolocation details, retrieves weather data using external APIs, and stores the results in a database to avoid repeated API calls.

The application exposes REST APIs to:

*Fetch weather information by pincode and date
*Store pincode location data separately
*Store weather data separately with database optimization

#Tech Stack

*Java 17
*Spring Boot
*Spring Data JPA
*H2 In-Memory Database
*OpenWeather API
*Maven
*REST APIs

#How to Run the Project

1.Navigate to the project directory (where pom.xml exists)

2.Build the project:-
mvn clean package

3.Run the application:-
java -jar target/weather-0.0.1-SNAPSHOT.jar


The server will start on port 8080.

API Endpoints
1. Fetch Weather Information

*URL-
/api/weather

*Method-
POST

*Request Body-

{
  "pincode": "411014",
  "for_date": "2020-10-15"
}


*Response-

{
  "id": 1,
  "pincode": "411014",
  "weatherDate": "2020-10-15",
  "temperature": 26.4,
  "humidity": 45,
  "pressure": 1012,
  "description": "clear sky"
}

#Internal Logic Overview

*Incoming requests are handled using REST controllers
*The database is checked first for existing weather data for the given pincode and date
*If data exists, it is returned directly from the database
*If data does not exist:
-The pincode is converted to latitude and longitude using a geocoding API
-Weather data is fetched using the coordinates
-The fetched data is stored in the database
-The stored data is returned in the response
*This approach minimizes external API calls and improves performance

#Database Design

*PincodeLocation
-Stores pincode with latitude and longitude
-Prevents repeated geocoding API calls

*WeatherData
-Stores weather information per pincode and date
-Prevents repeated weather API calls for the same input

*Validation
*The project fulfills all assessment requirements by:
-Using a REST-only backend architecture
-Storing pincode location and weather data separately
-Implementing database-first optimization
-Integrating external geocoding and weather APIs
-Exposing APIs with correct request and response formats

#Notes

*Historical weather data requires a paid OpenWeather API plan
*For this assignment, current weather data is fetched and cached against the requested date


Author
Sumit Singh