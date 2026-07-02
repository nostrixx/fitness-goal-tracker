# Fitness Goal Tracker

A full-stack web application that helps users set fitness goals, plan workouts, track nutrition, and monitor progress over time. The platform supports multiple user types — Standard Users, Premium Users, Trainers, Nutritionists, and Admins — each with their own level of access.

Built with **Spring Boot** on the backend and **React.js** on the frontend, connected through secure REST APIs.

---

## Features

- Secure user registration and login
- Role-based access for Users, Premium Users, Trainers, Nutritionists, and Admins
- Fitness goal creation and tracking
- Workout planning and exercise logging
- Nutrition and meal planning
- Progress monitoring with analytics
- Social features to connect with others
- Notifications for reminders and achievements
- Search and filtering across goals, workouts, and meals

---

## Tech Stack

| Layer | Technology |
|---|---|
| Frontend | React.js (port 8081) |
| Backend | Spring Boot (port 8080) |
| Database | Relational database via JPA |
| Authentication | JWT (token-based login) |
| Testing | JUnit (backend), React Testing Library (frontend) |

---

## How It Works

```mermaid
flowchart LR
    A[User] --> B[React Frontend]
    B --> C{Logged In?}
    C -- No --> D[Login / Signup]
    D --> B
    C -- Yes --> E[Spring Boot Backend API]
    E --> F[(Database)]
    E --> G[Role Check]
    G -- Allowed --> H[Return Requested Data]
    G -- Not Allowed --> I[Access Denied]
    H --> B
    I --> B
```

**In short:** a user interacts with the React app, which talks to the Spring Boot backend. The backend checks who the user is and what they're allowed to do, then reads or writes data in the database and sends the result back to the app.

---

## Data Overview

```mermaid
erDiagram
    USER ||--o{ GOAL : "sets"
    USER ||--o{ WORKOUT_PLAN : "creates"
    USER ||--o{ NUTRITION_PLAN : "follows"
    USER ||--o{ PROGRESS_ENTRY : "logs"
    USER ||--o{ NOTIFICATION : "receives"
    USER ||--o{ POST : "shares"
    GOAL ||--o{ PROGRESS_ENTRY : "tracked by"
    WORKOUT_PLAN ||--o{ EXERCISE : "includes"
    NUTRITION_PLAN ||--o{ MEAL : "includes"

    USER {
        string username
        string email
        string role
    }
    GOAL {
        string goalType
        number targetValue
        number currentValue
        string status
    }
    WORKOUT_PLAN {
        string planName
        string difficulty
    }
    EXERCISE {
        string name
        number sets
        number reps
    }
    NUTRITION_PLAN {
        string planName
        number calorieTarget
    }
    MEAL {
        string mealName
        number calories
    }
    PROGRESS_ENTRY {
        number value
        date logDate
    }
    NOTIFICATION {
        string message
        boolean isRead
    }
    POST {
        string content
        date postedAt
    }
```

---

## User Roles & Access

| Role | Can Do |
|---|---|
| Guest | Browse public info only |
| Standard User | Set goals, log workouts, basic nutrition & progress tracking |
| Premium User | Everything above + advanced analytics and meal plans |
| Trainer | Create workout plans, manage clients |
| Nutritionist | Create meal plans, give dietary guidance |
| Admin | Manage users and oversee the platform |

---

## Project Structure

```
backend/
 └── src/main/java/com/examly/springapp
     ├── configuration
     ├── controller
     ├── model
     ├── repository
     └── service

frontend/
 └── src
     ├── assets
     ├── components
     └── App.js
```

---

## Getting Started

```bash
# Backend
cd backend
./mvnw spring-boot:run        # runs on http://localhost:8080

# Frontend
cd frontend
npm install
npm start                     # runs on http://localhost:8081
```

---

## Testing

- Backend: unit and integration tests with JUnit
- Frontend: component tests with React Testing Library
- Security: authentication and access-control checks
