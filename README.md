# Spring Boot Backend API

A Java Spring Boot backend project demonstrating a typical layered REST API architecture.

## 🧰 Tech Stack

- Java
- Spring Boot
- Spring Web / REST
- Spring Data JPA
- Hibernate
- Maven
- JUnit
- SQL database configuration

## 🏗️ Project Structure

The application follows a layered backend structure:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Main components include:

- `ReviewerController` – REST API layer
- `ReviewerService` / `ReviewerServiceimp` – business/service layer
- `ReviewerRepository` – persistence layer
- `Reviewer` – entity/model
- `SpringbootBackendApplication` – Spring Boot entry point
- `src/test` – test source set

## ▶️ Run Locally

Make sure Java and Maven are installed.

```bash
./mvnw clean install
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

## 🎯 Learning Goals

This project is useful for practicing:

- REST API development
- Dependency Injection
- Controller-Service-Repository separation
- JPA/Hibernate persistence
- Maven project management
- Spring Boot testing

> This repository is a learning/project portfolio demonstrating Java backend development practices.
