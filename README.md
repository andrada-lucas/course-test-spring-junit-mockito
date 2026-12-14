# Spring Boot, JUnit 5 & Mockito - Practice & Course Projects

A comprehensive collection of hands-on Java projects, modules, and exercises designed to master **Unit Testing**, **Mocking**, **Integration Testing**, and **RESTful API development** using **Spring Boot**, **JUnit 5**, and **Mockito**.

---

## 🚀 Repository Modules

This repository is organized into several progressive practice modules and complete applications:

1. **`junit-indexcontroller`**
   - **Description**: Introduction to writing unit tests for Spring MVC controllers using JUnit.
   - **Key Focus**: Basic assertions, controller request handling, and test setup.

2. **`mockito`**
   - **Description**: Practical exercises focused on mocking dependencies, stubbing method calls, and verifying interactions using Mockito.
   - **Key Focus**: `@Mock`, `@InjectMocks`, `when().thenReturn()`, and `verify()`.

3. **`springboot-restful-books`**
   - **Description**: A full-featured RESTful API for managing books and reviews.
   - **Key Focus**: Spring Data JPA repositories, request validation, service layer logic, and controller unit tests (`MockMvc`).

4. **`booking-restaurant-api` / `booking-restaurant-api-mvn`**
   - **Description**: A robust restaurant reservation and management system API.
   - **Key Focus**: Advanced Spring Boot architecture, comprehensive service and controller testing (`RestaurantServiceTest`, `ReservationServiceTest`, `RestaurantControllerTest`), exception handling, and database integration.

---

## 💡 Key Concepts & Technical Skills

- **Testing Frameworks**: JUnit 5, Spring Boot Test (`@SpringBootTest`, `@WebMvcTest`).
- **Mocking & Isolation**: Mockito (`mock`, `spy`, `verify`, `any`, argument matchers).
- **Spring Ecosystem**: Spring Boot, Spring MVC, Spring Data JPA, Spring Security, Hibernate.
- **API Development**: RESTful endpoints, DTO mapping, Bean Validation, exception management.

---

## 🛠️ Getting Started

### Prerequisites
- Java 11 or higher (Java 17+ recommended)
- Maven 3.6+

### Running Tests
Navigate into any module directory and run the Maven test suite:
```bash
cd springboot-restful-books
./mvnw test
```

---

## 👤 Author

Developed by **Lucas Andrada**  
GitHub: [@andrada-lucas](https://github.com/andrada-lucas)
