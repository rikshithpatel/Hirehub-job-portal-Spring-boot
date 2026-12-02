## Architecture

This project follows **Monolithic Architecture**, where all the application modules, including Candidate Management, Company Management, Job Management, and Application Management, are developed and maintained within a single Spring Boot application.

The application follows a layered architecture:

- Controller Layer
- Service Layer
- Repository Layer
- Entity Layer
- DTO Layer
- Exception Handling Layer

All modules operate within a single deployable application and share the same application configuration and database.
