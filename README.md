# Smart Lost and Found System

A web-based application built for college campuses to help students manage lost and found items. Users can report items they've lost or found, search through existing reports, and manage claims.

## Core Features

- **User Accounts**: Login and registration for students/staff.
- **Reporting**: Forms to submit lost or found items with category, date, and description.
- **Search**: Filter and browse reported items to find matches.
- **Claims**: System to handle item owne rsip verification and claim status.
- **Custom UI**: Styled with a clean pink and white theme for campus use.

## Tech Stack

- **Backend**: Java 17+, Spring Boot
- **Database**: MySQL 8
- **Frontend**: HTML, CSS (Vanilla)
- **Dependencies**: Spring Data JPA, Maven

## Setup & Installation

### 1. Database Configuration
Create a database named `lost_and_found` in MySQL:
```sql
CREATE DATABASE lost_and_found;
```

Update `src/main/resources/application.properties` with your MySQL root password:
```properties
spring.datasource.password=your_password_here
```

### 2. Build and Run
Clone the repo and run it using Maven:
```bash
mvn package
mvn spring-boot:run
```
The app will be available at `http://localhost:8080`.

## Project Layout

- `src/main/java/com/smartlostfound/`: Contains the consolidated controller, service, and data models.
- `src/main/resources/`: Contains the database setup scripts (`setup.sql`, `data.sql`) and static assets.

## Notes
- Ensure MySQL is running on port 3306.
- The `setup.sql` file in the root directory contains the complete schema needed for initialization.
