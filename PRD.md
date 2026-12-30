# Academy Management System

## 1. Project Overview

Build a RESTful backend application called **Academy Management System** using Java and Spring Boot.

The platform is a simplified combination of Udemy and an in-person training management system.

The goal is to provide a learning environment for developing mid-level backend engineering skills, particularly:

- REST API design
- Relational database design
- Spring Boot architecture
- Spring Data JPA and Hibernate
- Complex entity relationships
- Database transactions
- Query optimization
- Business logic implementation
- Testing and application security

This project should be developed incrementally. Avoid implementing all modules at once.

## 2. Business Requirements

The platform supports three types of users:

### Students
- Browse available courses.
- Enroll in courses.
- Make payments.
- Attend classroom sessions.
- Access online course content.
- Submit course reviews.
- Receive completion certificates.

### Instructors
- Create and manage courses.
- Organize course sections and lessons.
- Schedule classroom sessions.
- View enrolled students.
- Monitor course statistics.

### Administrators
- Manage users.
- Manage course categories.
- Manage payments and coupons.
- Manage platform operations.

### Course Types

There are two types of courses:

1. Online courses: Students can enroll and access course content.
2. Classroom courses: Students enroll in scheduled classes with limited capacity.

The system must support course pricing, discounts, payments, cancellations, and refunds.

## 3. Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 LTS | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST APIs |
| Spring Data JPA | Database persistence |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Lombok | Boilerplate reduction |
| Spring Security | Authentication and authorization |
| Flyway | Database migrations |
| Bean Validation | Request validation |
| JUnit 5 | Unit and integration testing |
| Mockito | Mocking dependencies |
| Testcontainers | Database integration testing |
| Docker Compose | Local infrastructure |

## 4. Database Entities

Implement the following entities progressively.

| Entity | Responsibility |
|---|---|
| User | Common user information |
| StudentProfile | Student-specific information |
| InstructorProfile | Instructor-specific information |
| Course | Course information |
| Category | Course categorization |
| CourseCategory | Course-category relationship |
| CourseSection | Course chapters |
| Lesson | Individual lessons |
| CourseSession | Scheduled classroom sessions |
| Enrollment | Student enrollment |
| Payment | Enrollment payment |
| Coupon | Discount codes |
| CouponUsage | Tracks coupon usage |
| Review | Student course reviews |
| Certificate | Course completion certificates |
| Prerequisite | Course dependencies |

### Required Relationships

- User → StudentProfile: One-to-One
- User → InstructorProfile: One-to-One
- InstructorProfile → Course: One-to-Many
- Course ↔ Category: Many-to-Many
- Course → CourseSection: One-to-Many
- CourseSection → Lesson: One-to-Many
- Course → CourseSession: One-to-Many
- Course → Enrollment: One-to-Many
- StudentProfile → Enrollment: One-to-Many
- Enrollment → Payment: One-to-Many
- Enrollment → Review: One-to-One
- Enrollment → Certificate: One-to-One
- Course → Course: Self-referencing Many-to-Many for prerequisites

Important: Enrollment must be modeled as a separate entity, not a simple Many-to-Many relationship between Student and Course. It contains its own attributes and business lifecycle.

## 5. REST API Modules

### Module A: Authentication and Users

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register user |
| POST | /api/auth/login | Login |
| GET | /api/users/me | Current user |
| GET | /api/users/{id} | Get user |
| PATCH | /api/users/{id} | Update user |
| GET | /api/users | Search and filter users |
| DELETE | /api/users/{id} | Deactivate user |

### Module B: Course Management

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/courses | Create course |
| GET | /api/courses | List courses |
| GET | /api/courses/{id} | Get course details |
| PUT | /api/courses/{id} | Update course |
| DELETE | /api/courses/{id} | Archive course |
| POST | /api/courses/{id}/publish | Publish course |
| GET | /api/courses/search | Search courses |
| GET | /api/instructors/{id}/courses | Instructor courses |

Business rules:

- Only instructors can create courses.
- Instructors can only modify their own courses.
- Published courses cannot be deleted if they have active enrollments.
- A course can belong to multiple categories.
- A course can have multiple prerequisites.
- Course details should include sections, lessons, instructor information, and categories.

### Module C: Course Content Management

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/courses/{id}/sections | Create section |
| PUT | /api/sections/{id} | Update section |
| DELETE | /api/sections/{id} | Delete section |
| POST | /api/sections/{id}/lessons | Add lesson |
| PUT | /api/lessons/{id} | Update lesson |
| PATCH | /api/lessons/{id}/reorder | Reorder lessons |
| GET | /api/courses/{id}/content | Get complete course structure |

### Module D: Enrollment Management

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/courses/{id}/enrollments | Enroll in course |
| GET | /api/enrollments | List enrollments |
| GET | /api/enrollments/{id} | Enrollment details |
| PATCH | /api/enrollments/{id}/cancel | Cancel enrollment |
| GET | /api/students/{id}/enrollments | Student enrollments |
| GET | /api/courses/{id}/students | Enrolled students |

Enrollment statuses:

- PENDING
- ACTIVE
- COMPLETED
- CANCELLED
- EXPIRED

Business rules:

1. A student cannot enroll in the same course twice while an existing enrollment is active.
2. A student cannot enroll without completing course prerequisites.
3. Classroom courses cannot exceed their capacity.
4. Students cannot enroll in unpublished courses.
5. Enrollment state transitions must be validated.
6. Enrollment and payment operations must be transactionally consistent.

### Module E: Payments and Coupons

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/payments | Initiate payment |
| GET | /api/payments/{id} | Payment details |
| POST | /api/payments/{id}/confirm | Confirm payment |
| POST | /api/payments/{id}/refund | Refund payment |
| POST | /api/coupons | Create coupon |
| GET | /api/coupons/{code} | Validate coupon |
| GET | /api/coupons | List coupons |

Business rules:

- Coupons can have expiration dates.
- Coupons can have maximum usage limits.
- Coupons can be restricted to specific courses or categories.
- A student cannot reuse a coupon when its rules prohibit it.
- Payments must be associated with enrollments.
- Payment confirmation must be idempotent.
- Implement a simulated payment provider instead of integrating a real gateway.

### Module F: Reviews and Certificates

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/courses/{id}/reviews | Submit review |
| GET | /api/courses/{id}/reviews | List reviews |
| PUT | /api/reviews/{id} | Edit review |
| DELETE | /api/reviews/{id} | Delete review |
| POST | /api/enrollments/{id}/complete | Complete course |
| GET | /api/students/{id}/certificates | List certificates |

Business rules:

- Only enrolled students can review courses.
- A student can submit only one review per course.
- Only completed enrollments can receive certificates.
- Course ratings should be calculated from reviews.

## 6. Database Skills to Practice

Implement these operations using Spring Data JPA, JPQL, and native SQL.

### Basic operations
- INSERT
- UPDATE
- DELETE
- SELECT

### Intermediate operations
- JOIN
- JOIN FETCH
- Many-to-Many relationship management
- GROUP BY
- COUNT
- EXISTS
- Subqueries
- Pagination and filtering

### Advanced operations
- Transaction management
- Optimistic locking
- Pessimistic locking
- Concurrency control
- Aggregation queries
- Query optimization
- Database indexing
- N+1 query prevention

## 7. Suggested Package Structure

Use model, controller, service and repository structure.

## 8. Development Roadmap

### Phase 1 — Database and Basic CRUD

- Configure Spring Boot and PostgreSQL.
- Create User, Course, and Category entities.
- Implement CRUD endpoints.
- Practice One-to-One, One-to-Many, and Many-to-Many relationships.
- Implement DTO mapping and validation.

### Phase 2 — Complex Relationships

- Add CourseSection and Lesson.
- Implement Enrollment as a separate entity.
- Add CoursePrerequisite.
- Implement JPQL queries and pagination.
- Understand entity lifecycle and cascade behavior.

### Phase 3 — Business Logic

- Implement enrollment rules.
- Add payments and coupons.
- Implement transactions.
- Handle cancellations and refunds.
- Prevent duplicate enrollments.

### Phase 4 — Advanced Database Concepts

- Implement optimistic and pessimistic locking.
- Prevent classroom overbooking.
- Build statistics queries.
- Optimize N+1 queries.
- Practice database indexes and query execution plans.

### Phase 5 — Production Readiness

- Add Spring Security and JWT.
- Add integration tests.
- Implement global exception handling.
- Add Flyway migrations.
- Dockerize the application.
- Add OpenAPI/Swagger documentation.

## 9. Engineering Constraints

Follow these rules throughout the project:

1. Keep business logic out of controllers.
2. Never expose JPA entities directly through REST APIs.
3. Use request and response DTOs.
4. Avoid Lombok @Data on JPA entities.
5. Carefully manage equals(), hashCode(), and toString() for entities with relationships.
6. Avoid unnecessary bidirectional relationships.
7. Don't use CascadeType.ALL everywhere.
8. Avoid loading entire tables just to filter results in Java.
9. Use database transactions where appropriate.
10. Write integration tests for important business operations.
11. Use Flyway for schema migrations.
12. Use Hibernate ddl-auto=validate.
13. Prefer clear, maintainable code over premature abstraction.

## 10. Learning Approach

This is an educational project intended to develop mid-level backend engineering skills.

Do not generate the entire application at once.

Implement one phase at a time, with each phase reviewed before moving to the next.

For every feature:

1. Understand the business requirement.
2. Design the database changes.
3. Implement JPA entities and relationships.
4. Implement repository methods.
5. Implement service-layer business logic.
6. Implement REST controllers and DTOs.
7. Write tests.
8. Review database queries and potential performance issues.

Do not automatically provide complete solutions for learning exercises. Explain the problem, suggest approaches, and let the developer implement the solution first.

When reviewing code, explain the reasoning behind suggested changes, including trade-offs and alternative approaches.

The ultimate goal is to independently design, implement, test, and maintain production-quality Spring Boot backend applications.