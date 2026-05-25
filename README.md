# Wellness Dashboard (prototype)

Simple prototype combining a Java (Spring Boot) backend with a static HTML/CSS frontend.

Quick start

1. Build and run the backend (requires Java 17 and Maven):

```bash
mvn spring-boot:run
```

2. Open the frontend at: http://localhost:8080/

Notes
- Backend scaffold is in `src/main/java` with a basic REST controller at `/api`.
- H2 is configured as the development SQL database (file located at `./data/wellness`).
- Frontend static files are in `src/main/resources/static`.

Next steps
- Implement database models for hydration, nutrition, and ebooks.
- Add frontend pages, forms, and charts; integrate with the API.
- Add authentication, file storage, and optional external APIs.