# Spring WebFlux Advanced Logging with Correlation ID

This project demonstrates a Spring WebFlux application with advanced logging configuration using a Correlation ID. The Correlation ID is used to trace and correlate logs for a single request across distributed systems, making debugging and monitoring easier.

## Features
- **Spring WebFlux**: Reactive, non-blocking web framework.
- **Correlation ID Propagation**: Automatically generates or propagates a Correlation ID for each request.
- **Advanced Logging**: Logback configuration to include Correlation ID in all logs.
- **Custom WebFilter**: Injects Correlation ID into the Reactor context for downstream access.
- **Utility Class**: For Correlation ID management.

## Project Structure
```
src/main/java/com/springwebflux/
  ├── SpringWebfluxApplication.java
  ├── controller/
  │     └── PersonController.java
  ├── filter/
  │     └── CorrelationIdWebFilter.java
  ├── model/
  │     └── Person.java
  ├── repository/
  │     └── PersonRepository.java
  ├── service/
  │     └── PersonService.java
  └── util/
        └── CorrelationIdUtil.java
src/main/resources/
  ├── application.properties
  └── logback-spring.xml
```

## How Correlation ID Works
1. **Incoming Request**: The `CorrelationIdWebFilter` checks for a `X-Correlation-Id` header.
2. **Generation**: If not present, a new Correlation ID is generated.
3. **Propagation**: The Correlation ID is stored in the Reactor context and added to the response header.
4. **Logging**: All logs include the Correlation ID using MDC (Mapped Diagnostic Context).

## How to Run
1. **Clone the repository**
   ```bash
   git clone <repo-url>
   cd spring-webflux
   ```
2. **Build the project**
   ```bash
   mvn clean install
   ```
3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

## Example Request
```
curl -H "X-Correlation-Id: test-123" http://localhost:8080/persons
```

## Logging Configuration
- The `logback-spring.xml` file is configured to include the Correlation ID in each log entry:
  ```xml
  <pattern>%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - [%X{correlationId}] %msg%n</pattern>
  ```
- If the Correlation ID is not present, it will be generated and included automatically.

## Troubleshooting
- **Communications link failure**: Ensure your database server is running and accessible.
- **Connection refused**: Check your database connection settings in `application.properties`.

## Extending
- You can add more filters or enrich the logging context as needed.
- Integrate with distributed tracing systems (e.g., Sleuth, Zipkin) for more advanced scenarios.

## License
This project is licensed under the MIT License.

