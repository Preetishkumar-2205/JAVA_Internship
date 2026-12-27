# Module 5: User Management REST API

A REST API built with Spring Boot. It adds, lists, updates and deletes users, and saves them in MySQL.
It was tested with Postman.

## Tech stack
- Java 17 or newer
- Spring Boot (Spring Web, Spring Data JPA, Validation)
- Hibernate (JPA) and MySQL 8
- Maven

## Architecture
The code is split into layers. Each layer talks only to the one below it.

```
Postman (client)
      |
UserController      receives HTTP requests and checks the input
      |
UserService         business logic (find, create, update, delete)
      |
UserRepository      saves and reads data with Spring Data JPA
      |
MySQL (users table)
```

| Class | Job |
|---|---|
| `User` | Entity. Maps to the `users` table. |
| `UserRepository` | Database access. No SQL needed. |
| `UserService` | Logic. Returns 404 if a user is not found. |
| `UserController` | The API endpoints. |
| `ErrorHandler` | Turns validation and duplicate errors into JSON. |

## Database
- Database: `college` (the same one used in Module 4)
- Table: `users`, created automatically by Hibernate

| Column | Type | Rule |
|---|---|---|
| id | BIGINT | Primary key, auto increment |
| name | VARCHAR | Required |
| email | VARCHAR | Required, valid format, unique |

## How to run (Windows)
1. Install Java 17 or newer and MySQL 8.
2. Make sure the `college` database exists. Run `schema.sql` from Module 4, or run `CREATE DATABASE college;` in MySQL Workbench.
3. Open a terminal in the folder that has `pom.xml`.
4. Set your MySQL password and start the app:
```
$env:DB_PASSWORD="your_mysql_password"
.\mvnw.cmd spring-boot:run
```
5. The API runs at `http://localhost:8080`.

The password is read from the `DB_PASSWORD` environment variable, so it is not stored in the code.

## API endpoints
| Method | URL | Description | Success |
|---|---|---|---|
| POST | /api/users | Add a user | 201 Created |
| GET | /api/users | List all users | 200 OK |
| GET | /api/users/{id} | Get one user | 200 OK |
| PUT | /api/users/{id} | Update a user | 200 OK |
| DELETE | /api/users/{id} | Delete a user | 204 No Content |

## Error responses
| Code | When |
|---|---|
| 400 Bad Request | Name is empty or the email is not valid |
| 404 Not Found | No user with that id |
| 409 Conflict | The email already exists |

## Sample requests
Add a user: `POST /api/users`
```json
{"name": "Test User", "email": "test@example.com"}
```

Response:
```json
{"id": 1, "name": "Test User", "email": "test@example.com"}
```

Update a user: `PUT /api/users/1`
```json
{"name": "New Name", "email": "test@example.com"}
```

Validation error: `POST /api/users`
```json
{"name": "", "email": "abc"}
```
Response (400):
```json
{"name": "Name is required", "email": "Email is not valid"}
```

## Postman testing
Tested in Postman with these results:

| Test | Result |
|---|---|
| POST a new user | 201 Created |
| GET all users | 200 OK |
| PUT an existing user | 200 OK |
| POST the same email again | 409 Conflict |
| POST an empty name | 400 Bad Request |
| GET a missing id | 404 Not Found |
| DELETE a user | 204 No Content |

Screenshots are in the `screenshots` folder, if added.
