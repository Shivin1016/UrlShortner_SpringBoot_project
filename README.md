# SnapLink - Premium URL Shortener Service

SnapLink is a high-performance, modern URL Shortener service built with Spring Boot, Thymeleaf, and MySQL. It features a premium dark-themed glassmorphism user interface designed for a seamless user experience.

---

## 📸 Screenshots

### 1. Landing Page
Here is the homepage where you can paste any long URL to shorten:

![Homepage Landing Screen](docs/images/homepage.png)

### 2. Short URL Result
After shortening, you get a clean summary of your link along with a one-click **Copy to Clipboard** button:

![Short URL Result Page](docs/images/resultpage.png)

---

## ✨ Features

- **Modern Dark UI**: Fluid animations and neon accents with Outfit & Plus Jakarta Sans typography.
- **Copy to Clipboard**: Quick copying mechanism with live visual "Copied!" checkmark feedback.
- **Dual Database Profiles**:
  - **Local Development**: In-memory H2 database (no installation required).
  - **Production/Staging**: Connected to MySQL database.
- **Fully Responsive**: Mobile-first design adapting perfectly from mobile screens to wide monitors.

---

## 🛠️ Tech Stack

- **Backend**: Java 21, Spring Boot 4.1.0, Spring Data JPA
- **Database**: MySQL (Default) / H2 In-Memory (Dev Profile)
- **Frontend**: HTML5, Thymeleaf Template Engine, Lucide Icons, Vanilla CSS3

---

## 🚀 Running the Application

### Prerequisites
- Java 21 SDK
- MySQL Server (if running default profile)

### Run with Dev Profile (H2 In-Memory Database)
Ideal for testing the application immediately without configuring MySQL:
```bash
# Windows
.\gradlew bootRun --args='--spring.profiles.active=dev'

# Linux / macOS
./gradlew bootRun --args='--spring.profiles.active=dev'
```

### Run with Default Profile (MySQL Database)
Ensure your MySQL server is running, then start the application:
```bash
# Windows
.\gradlew bootRun

# Linux / macOS
./gradlew bootRun
```

*Note: Make sure to configure your MySQL connection password in `src/main/resources/application-local.properties`.*

---

## 📦 Building the Application

To build the executable JAR file:
```bash
# Run Gradle build
.\gradlew build
```
The compiled JAR will be available in the `build/libs/` directory.
