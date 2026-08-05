# BabyCare Clinic — Appointment Booking System

A full-stack **Baby Health Care Appointment Booking System** built with:
- **Backend:** Spring Boot 3 (Java 17), Spring Data JPA, Spring Security Crypto (BCrypt)
- **Database:** MySQL
- **Frontend:** Plain HTML, CSS, and JavaScript (served as static files by Spring Boot)

## Features
- User **Registration** and **Login** (passwords hashed with BCrypt, session-based auth)
- **Book appointments** for your baby (doctor, service type, date, time, notes)
- **View and cancel** your own appointments
- Data persisted in **MySQL** via Spring Data JPA (tables auto-created)

## Project Structure
```
babycare-appointment/
├── pom.xml
└── src/main/
    ├── java/com/babycare/
    │   ├── BabycareApplication.java
    │   ├── config/SecurityConfig.java        # BCrypt password encoder bean
    │   ├── controller/
    │   │   ├── AuthController.java           # /api/auth/register, /login, /logout, /session
    │   │   └── AppointmentController.java    # /api/appointments (CRUD)
    │   ├── dto/                              # request/response objects
    │   ├── model/
    │   │   ├── User.java
    │   │   └── Appointment.java
    │   ├── repository/
    │   │   ├── UserRepository.java
    │   │   └── AppointmentRepository.java
    │   └── service/
    │       ├── UserService.java
    │       └── AppointmentService.java
    └── resources/
        ├── application.properties            # MySQL connection config
        └── static/
            ├── index.html                    # Landing page
            ├── login.html
            ├── register.html
            ├── dashboard.html                # Booking form + appointment list
            ├── css/style.css
            └── js/app.js
```

## 1. Setup MySQL
Make sure MySQL is installed and running. The app will auto-create the
`babycare_db` database on first run (via `createDatabaseIfNotExist=true`),
and Hibernate will auto-create the `users` and `appointments` tables.

Update the credentials in `src/main/resources/application.properties` to match your MySQL setup:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/babycare_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

If you'd rather create the database manually first:
```sql
CREATE DATABASE babycare_db;
```

## 2. Run the application

Using Maven:
```bash
cd babycare-appointment
mvn spring-boot:run
```

Or build a jar and run it:
```bash
mvn clean package
java -jar target/babycare-appointment-1.0.0.jar
```

The app starts on **http://localhost:8089**

## 3. Use the app
1. Open `http://localhost:8089` — landing page
2. Click **Register** → create an account (name, email, phone, password)
3. **Login** with your new credentials
4. You'll land on the **Dashboard**, where you can:
   - Book a new appointment (baby name, age, doctor, service, date/time, notes)
   - View all your booked appointments
   - Cancel a pending/confirmed appointment

## API Endpoints (for reference)

| Method | Endpoint              | Description                    |
|--------|------------------------|--------------------------------|
| POST   | `/api/auth/register`   | Create a new account           |
| POST   | `/api/auth/login`      | Log in (creates session)       |
| POST   | `/api/auth/logout`     | Log out (destroys session)     |
| GET    | `/api/auth/session`    | Check current login session    |
| POST   | `/api/appointments`    | Book a new appointment         |
| GET    | `/api/appointments`    | List logged-in user's appointments |
| DELETE | `/api/appointments/{id}` | Cancel an appointment        |

## Notes
- Passwords are never stored in plain text — they're hashed with **BCrypt**.
- Authentication is **session-based** (HttpSession), so no extra token management is needed on the frontend — the browser cookie handles it.
- `spring.jpa.hibernate.ddl-auto=update` will automatically create/update the `users` and `appointments` tables when the app starts — no manual SQL needed.
- To reset all data, drop the database: `DROP DATABASE babycare_db;` and restart the app.
