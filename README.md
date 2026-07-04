# AI Astrology App - Backend (Spring Boot)

AI-powered personalized astrology app. Backend calculates zodiac sign & numerology
from user's DOB, then sends that data to Gemini API to generate personalized
horoscope predictions.

## Setup

1. **Import into Eclipse/IntelliJ**
   - File → Import → Existing Maven Project → select this folder

2. **MySQL**
   - Create is automatic (`createDatabaseIfNotExist=true`), just make sure MySQL is running
   - Update `src/main/resources/application.properties` with your MySQL username/password

3. **Gemini API Key**
   - Get a free key: https://aistudio.google.com/apikey
   - Paste it into `application.properties` → `gemini.api.key`

4. **JWT Secret**
   - Replace `jwt.secret` in `application.properties` with your own random string (min 32 chars)

5. **Run**
   - `mvn spring-boot:run` or run `AstroApplication.java` directly
   - Server starts on `http://localhost:8080`

## API Endpoints

| Method | Endpoint                        | Auth | Description                     |
|--------|----------------------------------|------|----------------------------------|
| POST   | /api/auth/signup                 | No   | Register new user, returns JWT  |
| POST   | /api/auth/login                  | No   | Login, returns JWT              |
| POST   | /api/horoscope/birth-details     | Yes  | Save DOB/time/place              |
| GET    | /api/horoscope/today?category=X  | Yes  | Get today's AI horoscope        |
| GET    | /api/horoscope/history           | Yes  | Get all past readings           |

For protected routes, send header: `Authorization: Bearer <token>`

## Sample Requests

**Signup**
```json
POST /api/auth/signup
{
  "name": "Bibhu",
  "email": "bibhu@example.com",
  "password": "test1234"
}
```

**Save Birth Details**
```json
POST /api/horoscope/birth-details
{
  "dob": "2003-05-14",
  "birthTime": "14:30:00",
  "birthPlace": "Bhubaneswar"
}
```

**Get Today's Horoscope**
```
GET /api/horoscope/today?category=career
```

## Next Steps (Frontend)
- React app with Tailwind
- Pages: Login/Signup, Birth Details Form, Dashboard (today's horoscope + history)
- Store JWT in memory/context, attach to Axios requests via interceptor
