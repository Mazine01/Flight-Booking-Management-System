# Flight Management System (FMS) Backend API

This project implements a scalable, secure Flight Management System (FMS) backend API built on Java Spring Boot. It manages core airline operations, focusing heavily on robust security and Role-Based Access Control (RBAC) to secure administrative and user-facing endpoints.

This project demonstrates expertise in enterprise-grade backend development, relational database modeling, and Spring Security implementation.

# 1. Project Stack and Core Technologies

Category                   Technology               Focus Skill Highlighted

Backend Framework      Java Spring Boot 3          Building robust, modular, and dependency-injected services.

Security                Spring Security            Implemented RBAC for Admin/User roles, ensuring secure API endpoints and separate resource access.

Data Persistence        MySQL (Hibernate JPA)       Modeled complex relational data (Flights, Passengers, Bookings).

Architecture          RESTful APIs (JWT/OAuth2 Ready)    Designed stateless APIs following industry best practices.

# 2. Security and Role-Based Access Control (RBAC)

The system is configured with two distinct security roles, each governing access to specific API resources, simulating a production environment with segregated duties.

Implementation Details:

Role Definitions: ROLE_ADMIN and ROLE_USER.

Authentication: Uses username/password for login, generating a secure token (e.g., JWT) for subsequent requests.

Authorization: @PreAuthorize annotations (or equivalent configuration) secure controller methods, ensuring:

Admin Dashboard/Endpoints (/admin/**) are restricted to ROLE_ADMIN only.

User Endpoints (/api/v1/bookings/my-trips) are accessible to both ROLE_ADMIN and ROLE_USER.

# 3. Key Functionality and API Endpoints

The API is structured to support both administrative scheduling/updates and general user booking/inquiry functions.

Functionality           Endpoint Example         Required Role        Description

Admin Login              /auth/login                 N/A              Authenticates user credentials.

Admin: Scheduling        /admin/flights            ROLE_ADMIN        Create or update flight schedules.

Admin: Status Update     /admin/flights/status    ROLE_ADMIN         Update real-time flight status (Delayed, Cancelled).

User: Flight Search       /api/flights/search     ROLE_USER          Search scheduled flights by criteria.

User: Booking             /api/bookings            ROLE_USER          Create a new flight reservation.

User: Dashboard          /api/user                 ROLE_USER          View all trips associated with the logged-in user.

# 4. Getting Started (Running the Application)

# A. Prerequisites

Java Development Kit (JDK) 17+

Maven or Gradle (for dependency management)

A running PostgreSQL or MySQL instance (configured via application.properties)

# B. Build and Run (Local)

Clone the repository.

Build the project using Maven or Gradle to generate the executable JAR:

# Maven example
mvn clean install


Run the JAR file:

java -jar target/fms-0.0.1-SNAPSHOT.jar


The application will start on http://localhost:8081
