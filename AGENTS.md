# AGENTS.md - EcomApp Development Guide

## Project Overview

**EcomApp** is a Spring Boot 3.5.14 e-commerce application built with Maven and Java 21. It follows a classic **MVC (Model-View-Controller) architecture** with a RESTful API layer. The project is early-stage with a single `Product` entity and minimal controller implementation.

### Tech Stack
- **Framework**: Spring Boot 3.5.14 (parent POM)
- **Build Tool**: Maven (Java 21)
- **Database**: H2 in-memory database (development)
- **ORM**: Spring Data JPA with Hibernate
- **Code Generation**: Lombok for reducing boilerplate
- **DevTools**: Spring Boot DevTools for hot-reload during development
- **Testing**: JUnit 5 with Spring Boot Test context

## Architecture Pattern

### Project Structure
```
src/main/java/com/sudhanshu/ecomApp/
  ├── EcomAppApplication.java          # Main Spring Boot entry point
  ├── Model/                            # JPA Entity classes
  │   └── Product.java                 # Core product domain entity
  └── Controller/                       # REST endpoint handlers
      └── Product_controller.java       # API routes (all under /api base path)
```

### Key Design Patterns

1. **Entity-Controller Pattern**: Entities (Model/) directly map to REST endpoints. The `Product.java` entity uses JPA annotations with Lombok decorators (`@Entity`, `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`) to reduce boilerplate code.

2. **Request Mapping Convention**: All controllers use class-level `@RequestMapping("/api")` with method-level mappings. Example: `Product_controller` routes all methods under `/api`.

3. **In-Memory Development Database**: H2 is configured via `application.properties` with `spring.jpa.hibernate.ddl-auto=update` for automatic schema creation. This means schema changes are auto-applied on startup—important for rapid development.

## Critical Development Workflows

### Build & Run
```bash
# Clean build and run the application
./mvnw clean spring-boot:run

# On Windows (if ./mvnw doesn't work)
mvnw.cmd clean spring-boot:spring-boot:run

# Build JAR (without running)
./mvnw clean package
```

### Testing
```bash
# Run all tests
./mvnw test

# Run single test class
./mvnw -Dtest=EcomAppApplicationTests test
```

### Key Development Notes
- **DevTools Active**: Spring Boot DevTools is enabled for runtime code reload when classpath changes occur
- **H2 Console**: Consider enabling `spring.h2.console.enabled=true` in `application.properties` for SQL debugging
- **Lombok Processing**: Maven compiler plugin explicitly configures Lombok annotation processing for both compile and test phases—critical for local builds

## Project-Specific Conventions & Patterns

### Naming Conventions
- **Classes**: PascalCase (`Product_controller`, `EcomAppApplication`) with underscores for multi-word components
- **Fields**: camelCase with potential typos (e.g., `prive` instead of `price`, `catogory` instead of `category`, `quantiy` instead of `quantity`)—preserve exact field names when working with entity

### Code Generation (Lombok)
All entities use Lombok decorators:
- `@Data` → auto-generates getters, setters, `toString()`, `equals()`, `hashCode()`
- `@NoArgsConstructor` + `@AllArgsConstructor` → constructor overloads
- **When adding fields**: Always include these annotations on entities

### Entity Schema Management
- JPA entities automatically create tables via `ddl-auto=update`
- `@Id` marks the primary key (currently `int id` on Product)
- No Repository/Service layer exists yet—this is a common next step

### API Endpoint Pattern
- Base path: `/api`
- Current only endpoint: `GET /api/` → returns "Hello world"
- **When adding endpoints**: Use `@GetMapping`, `@PostMapping`, etc. (Spring 4.3+) inside controller classes mapped to `/api`

## Critical Integration Points

### Spring Boot Autoconfiguration
- `@SpringBootApplication` on main class enables auto-scanning of `com.sudhanshu.ecomApp` package and subpackages
- JPA/Hibernate auto-configuration provided by `spring-boot-starter-data-jpa` dependency
- Web layer via `spring-boot-starter-web`

### Database Persistence
- H2 JDBC URL: `jdbc:h2:mem:sudhanshu` (in-memory, resets on restart)
- **For production**: Switch to persistent database (MySQL, PostgreSQL) and update `application.properties`
- Hibernate DDL: Auto-updates schema—disable `ddl-auto=update` in production

### Dependency Resolution
- All Spring versions managed by parent POM `spring-boot-starter-parent:3.5.14`
- **Do not override Spring versions**—leverage the parent alignment
- Lombok is optional in build (won't be included in final JAR), but required for compilation

## Adding Features: Quick Reference

### Add a new REST endpoint
1. Add method to `Product_controller` with `@GetMapping("path")` or `@PostMapping("path")`
2. Use Spring dependency injection: `@Autowired private ProductRepository repository;`
3. No Repository exists yet—will need to create it if querying beyond simple responses

### Add a new Entity
1. Create class in `Model/` package with JPA annotations
2. Include `@Entity`, `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`
3. Mark ID with `@Id`
4. Schema auto-creates on app restart (due to `ddl-auto=update`)

### Add a test
1. Create test class in `src/test/java/com/sudhanshu/ecomApp/` with `@SpringBootTest`
2. Use JUnit 5 (`@Test` annotation)
3. Spring context auto-loads for testing

---

**Last Updated**: May 2026 | **Java Version**: 21 | **Spring Boot**: 3.5.14

