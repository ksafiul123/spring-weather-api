# Weather Information Service

A Spring Boot REST API that returns current weather data for any city using [WeatherAPI.com](https://www.weatherapi.com).

## Endpoint

### GET /api/weather

Returns current weather information for the specified city.

**Query Parameter:**

| Parameter | Type   | Required | Description          |
|-----------|--------|----------|----------------------|
| `city`    | String | Yes      | Name of the city     |

**Example Request:**
GET /api/weather?city=Dhaka


**Example Response (200 OK):**
```json
{
  "city": "Dhaka",
  "country": "Bangladesh",
  "latitude": 23.72,
  "longitude": 90.41,
  "temperatureCelsius": 30.5,
  "windKph": 11.2,
  "humidity": 78
}
```

**Error Responses:**

| Status | Meaning                     |
|--------|-----------------------------|
| 400    | City parameter is missing   |
| 404    | City not found              |
| 500    | Internal server error       |

## Setup & Running

### 1. Get a free API key
Sign up at [weatherapi.com](https://www.weatherapi.com) and copy your API key.

### 2. Set the environment variable

**Linux/macOS:**
```bash
export WEATHER_API_KEY=your_api_key_here
```

**Windows (CMD):**
```cmd
set WEATHER_API_KEY=your_api_key_here
```

### 3. Run the app
```bash
./mvnw spring-boot:run
```

### 4. Test it
```bash
curl "http://localhost:8080/api/weather?city=Dhaka"
```

## Security Note
The API key is **never hardcoded**. It is loaded from the `WEATHER_API_KEY` environment variable at runtime.