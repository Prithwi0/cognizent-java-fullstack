# Spring Boot Project Structure and Concepts

This document explains the fundamental concepts and the project structure used in this Spring Boot assignment.

## Spring Boot Benefits
Spring Boot simplifies the development of Spring-based applications by providing:
*   **Auto-Configuration:** Automatically configures your Spring application based on the jar dependencies you have added.
*   **Standalone:** Allows you to create standalone Spring applications with embedded servers (like Tomcat) without requiring deployment to an external web server.
*   **Opinionated Defaults:** Provides sensible defaults for configurations, reducing boilerplate code and XML configuration.
*   **Production-Ready Features:** Provides built-in features like health checks, metrics, and externalized configuration out-of-the-box.

## @SpringBootApplication
The `@SpringBootApplication` annotation is a convenience annotation that combines three key annotations:
*   `@Configuration`: Tags the class as a source of bean definitions for the application context.
*   `@EnableAutoConfiguration`: Tells Spring Boot to start adding beans based on classpath settings, other beans, and various property settings.
*   `@ComponentScan`: Tells Spring to look for other components, configurations, and services in the specified package, allowing it to find your controllers and services.

## Project Structure

### src/main/java
This directory contains the core Java source code for the application. All your business logic, models, controllers, and services are written and stored here, typically organized by packages (e.g., `com.cognizant.springlearn`).

### src/main/resources
This directory contains non-Java resources that your application requires at runtime. This includes:
*   **`application.properties` or `application.yml`**: Application configuration files.
*   **XML Configuration Files**: e.g., `date-format.xml` or `country.xml` for legacy bean definitions.
*   Static assets and templates (if building a web application).

### src/test/java
This directory contains all the testing code (unit tests, integration tests) for your application. It mirrors the package structure of `src/main/java` but is completely isolated from production code during packaging.

### pom.xml
The Project Object Model (POM) is the core of a project's configuration in Maven. It contains:
*   Information about the project (version, name, description).
*   Dependencies required by the project.
*   Plugins used for building, testing, and packaging the application.
*   Inheritance details (e.g., inheriting from `spring-boot-starter-parent`).

## Maven Dependency Hierarchy
Maven resolves dependencies through a hierarchy to manage versions effectively:
1.  **Parent POM**: Spring Boot projects typically inherit from `spring-boot-starter-parent`, which provides default dependency versions and plugin configurations.
2.  **Starters**: By declaring a single starter dependency (like `spring-boot-starter-web`), Maven automatically resolves and brings in a tree of related transitive dependencies (like Spring MVC, Tomcat, JSON parsers, etc.).
3.  **Transitive Dependencies**: If Project A depends on Project B, and Project B depends on Project C, Maven will automatically pull in Project C when you declare a dependency on Project B. This forms a complete tree, simplifying dependency management.
