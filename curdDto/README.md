# curdDto

A Spring Boot REST API for students that uses separate request and response DTOs, with validation on create. Built while following Spring lectures. In progress.

## Structure

| Package | Contents |
|---------|----------|
| `controller` | `StudentController` |
| `service` | `StudentService`, including the DTO and entity mapping |
| `repository` | `StudentRepository` (Spring Data JPA) |
| `entity` | `Student` |
| `dto` | Request and response DTOs for create and update |

## Endpoints

| Method | Endpoint | Action |
|--------|----------|--------|
| POST | `/api/student/create` | Create a student |
| GET | `/api/student/get?id=1` | Read one student |
| GET | `/api/student/getAll` | Read all students |
| PUT | `/api/student/update?id=1` | Update a student |
| DELETE | `/api/student/delete?id=1` | Permanently delete |
| PATCH | Path being fixed | Soft delete |

## Sample create request

```json
{
  "name": "Test Student",
  "age": 19,
  "rollNo": 101,
  "email": "student@example.com",
  "subject": "Java"
}
```

## Validation on create

- `name`: required, 2 to 50 characters
- `age`: required, at least 18
- `rollNo`: required
- `email`: required, must be a valid email
- `subject`: required

## How to run

1. Create a MySQL database named `student_curd_db`.
2. Set your own password in `application.properties`, and do not commit it.
3. Run `CurdDtoApplication`.

## Known limitations

- Validation on update is not working yet.
- No automated tests yet.