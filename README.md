# Candidate Management System

## About the Project

The Candidate Management System is a Java Spring Boot application developed to manage candidate information.

The main purpose of this project is to make it easy to add, view, update, delete, and search candidate details.

This project was developed as part of a software engineering assignment.

## Features

The application supports the following operations:

- Add a new candidate.
- View all candidates.
- View candidate details using their ID.
- Update candidate information.
- Delete a candidate.
- Search candidates by name.
- Filter candidates based on skills, experience, and company.
- Update a candidate's experience without changing other details.
- View candidate records using pagination.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Swagger
- JUnit
- Git and GitHub

## Database Setup

This project uses PostgreSQL to store candidate information.

First, create a database with the name:

```sql
CREATE DATABASE candidate_db;
```

Then update your database username and password in the `application.properties` file.

## How to Run the Project

1. Clone or download this project.
2. Open the project in Eclipse.
3. Make sure Java 17 is configured.
4. Update the PostgreSQL database credentials.
5. Wait for Maven dependencies to download.
6. Run `CandidateManagementSystemApplication.java`.

The application will start at:

`http://localhost:8080`

## Testing the APIs

I have integrated Swagger to make API testing easier.

After starting the application, open:

`http://localhost:8080/swagger-ui.html`

You can view all available APIs and test them directly from Swagger.

## Logging

The application also includes logging to track incoming requests, application activities, response status, and errors.

Log files are stored in the `logs` folder.

## Running Tests

To execute the automated tests, run:

```bash
mvn test
```

## Future Improvements

Some features that can be added in the future:

- User login and authentication.
- Role-based access.
- Better reporting and candidate history.
- Docker support.
- CI/CD integration.

## Author

Developed as a Java Spring Boot backend project.

**GitHub Repository:**  
https://github.com/Abhi-3011/CMS
