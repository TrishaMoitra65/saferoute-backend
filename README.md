# Saferoute - Backend API

This is the backend server for the Saferoute application, a full-stack web app designed for women's safety. It handles user authentication, incident reporting, and calculates real-time safety scores for geographic locations.

The React frontend for this project can be found here: [github.com/TrishaMoitra65/saferoute-frontend](https://github.com/TrishaMoitra65/saferoute-frontend)


# Features

* Secure Authentication: Full user registration and login system using Spring Security and JWT (JSON Web Tokens).
* Incident Management: Secure endpoints for logged-in users to create, view, and delete safety incidents.
* Safety Score API: A complex endpoint that calculates a dynamic safety score for any given latitude and longitude based on nearby incidents.
* Database Integration: Connects to an Oracle  database using Spring Data JPA.
* Error Handling: Centralized exception handling for clean error responses.


# Technologies Used

* Java 17
* Spring Boot: For the main framework and REST API.
* Spring Security: For authentication and JWT management.
* Spring Data JPA (Hibernate): For database interaction.
* Oracle Database: As the production-grade database.
* Maven: For project management and dependencies.
