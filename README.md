# LandonHotelApp

A full-stack Java / Spring Boot + Angular application for the fictional “Landon Hotel” chain.  

---

## Table of Contents

- [About](#about)  
- [Features](#features)  
- [Technologies](#technologies)  
- [Architecture & Design](#architecture--design)  
- [Getting Started](#getting-started)  
  - [Prerequisites](#prerequisites)  
  - [Installation](#installation)  
  - [Running Locally](#running-locally)  
  - [Building a Docker Image](#building-a-docker-image)  
- [Usage](#usage)  
- [Testing](#testing)  
- [Contributing](#contributing)  
- [License](#license)  
- [Author](#author)

---

## About

LandonHotelApp is a sample enterprise-style hotel management web application.  
It demonstrates capabilities including:

- A Java backend built with Spring Boot, implementing multithreading, RESTful APIs, business-logic services, etc.  
- A front-end UI built with Angular (TypeScript) to provide a responsive user experience.  
- Validation, UI customization, and unit testing across front and back ends.  
- Containerization: a Dockerfile is included to build the application into a Docker image and run in a container environment.  
- Designed as a learning and portfolio project to showcase advanced Java web application skills.

---

## Features

- **Authentication & Authorization**: (if applicable) – user login, roles (admin, manager, guest)  
- **Hotel Management**: manage hotel properties, rooms, bookings  
- **Booking System**: create and manage reservations, check-in, check-out  
- **Multithreading**: backend services designed to handle concurrent operations  
- **Currency & Time-Zone Support**: e.g., translate messages to different languages/time zones, currency exchange (as per assignment)  
- **Docker Support**: build and run the backend (and possibly frontend) in a container via Dockerfile  

---

## Technologies

- **Backend**:  
  - Java 11+ (or whichever version you’ve used)  
  - Spring Boot  
  - Maven (wrapper included: `mvnw`, `mvnw.cmd`)  
- **Frontend**:  
  - Angular (TypeScript)  
  - HTML, CSS  
  - JavaScript  
- **Containerization**:  
  - Docker – `Dockerfile` included  
- **Other**:  
  - Multithreading libraries / Java concurrency  
  - Validation frameworks  
  - Unit testing frameworks (JUnit, Mockito, etc.)  

---

## Architecture & Design

The LandonHotelApp follows a typical layered architecture:

Frontend (Angular)
↓  REST API calls
Backend (Spring Boot)
↓  Service Layer (multithreaded operations)
↓  Repository/Data Access Layer
Database (e.g., H2, MySQL)

Key points:

- The service layer uses Java concurrency to handle tasks such as language translation, timezone conversions, currency exchange in parallel.  
- The frontend is decoupled from backend logic, communicating solely via REST endpoints.  
- Containerized deployment via Docker for portability and DevOps readiness.

---

## Getting Started

### Prerequisites

- Java 11+ (or Java version compatible with your project)  
- Node.js & npm (for Angular frontend)  
- Docker (for building/running the container)  
- Git  

### Installation

1. Clone the repository:
   git clone https://github.com/rBigChill/LandonHotelApp.git
   cd LandonHotelApp

2. Backend setup:

   cd backend-folder (if separate)  # adjust path if needed
   ./mvnw clean install

3. Frontend setup:

   cd frontend-folder  # adjust path if needed
   npm install
   npm run build

### Running Locally

* To start the backend:

  ./mvnw spring-boot:run

* To start the frontend (development mode):

  npm start

* Then navigate to `http://localhost:4200` (or your configured port) to access the UI.

### Building a Docker Image

1. Ensure Docker is running.
2. From the project root:

   docker build -t landonhotelapp:latest .

3. Run the container:

   docker run -p 8080:8080 landonhotelapp:latest

4. Access via `http://localhost:8080` (or whichever port you expose).

---

## Usage

Once running, you can:

* Log in (or create a test user)
* Browse hotels and room availability
* Create/modify bookings
* View multilingual/time-zone adjusted messages
* Test currency conversion features
* Explore multithreaded backend operations in action

---

## Testing

* Backend: run unit tests via Maven:

  ./mvnw test

* Frontend: run Angular tests (if configured):

  npm test
