# Mini LMS (Learning Management System)

A full-stack Learning Management System built with Spring Boot 3 and React 18, featuring course management, student enrollment, progress tracking, and role-based access control.

## 🏗️ Architecture

**Monorepo Structure:**
- `/server` - Spring Boot 3.2 backend (Java 21)
- `/client` - React 18 + TypeScript + Vite frontend
- `/infra` - Docker Compose for PostgreSQL + pgAdmin

## 🛠️ Tech Stack

### Backend
- **Framework:** Spring Boot 3.2.0 (Java 21)
- **Security:** Spring Security + JWT Authentication
- **Database:** PostgreSQL 16 + Spring Data JPA
- **Migration:** Flyway
- **Build:** Maven
- **Testing:** JUnit 5, Mockito, Testcontainers
- **Utilities:** Lombok, MapStruct

### Frontend
- **Framework:** React 18 + TypeScript
- **Build Tool:** Vite
- **Routing:** React Router v6
- **State Management:** Zustand
- **Data Fetching:** TanStack Query (React Query)
- **Styling:** Tailwind CSS + shadcn/ui
- **HTTP Client:** Axios
- **Markdown:** React Markdown

### Infrastructure
- **Database:** PostgreSQL 16
- **Admin Tool:** pgAdmin 4
- **Containerization:** Docker Compose

## 📋 Features

### User Roles
- **ADMIN** - User management, course moderation, publish control
- **INSTRUCTOR** - Create and manage courses, lessons, and content
- **STUDENT** - Browse courses, enroll, track progress, add comments

### Core Functionality
- **Authentication & Authorization** - JWT-based with role-based access control
- **Course Management** - CRUD operations, publishing, categorization
- **Lesson Management** - Video lessons, markdown content, ordering
- **Enrollment System** - Student course enrollment with progress tracking
- **Progress Tracking** - Per-lesson completion status
- **Comments** - Lesson-based discussion system
- **Search & Filter** - Course catalog with pagination

## 🚀 Quick Start

### Prerequisites
- **Java 21** - [Download](https://adoptium.net/)
- **Node.js 18+** - [Download](https://nodejs.org/)
- **Docker & Docker Compose** - [Download](https://www.docker.com/)
- **Maven 3.8+** (or use included wrapper)

## 🎨 Tech Highlights

- **JWT Authentication** - Secure token-based auth with role-based access control
- **Flyway Migrations** - Database version control with seed data
- **Testcontainers** - Integration tests with real PostgreSQL
- **React Query** - Efficient data fetching with caching
- **shadcn/ui** - Beautiful, accessible component library
- **Responsive Design** - Mobile-first approach with Tailwind CSS


## 📁 Project Structure

```
MiniLMS/
├── infra/
│   ├── docker-compose.yml
│   └── env.sample
├── server/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/lms/
│   │   │   │   ├── LmsServerApplication.java
│   │   │   │   ├── auth/          # Authentication & JWT
│   │   │   │   ├── users/         # User management
│   │   │   │   ├── courses/       # Course CRUD
│   │   │   │   ├── lessons/       # Lesson management
│   │   │   │   ├── enrollments/   # Enrollment system
│   │   │   │   ├── progress/      # Progress tracking
│   │   │   │   ├── comments/      # Comment system
│   │   │   │   ├── admin/         # Admin operations
│   │   │   │   ├── config/        # Security, CORS, JWT
│   │   │   │   └── common/        # Shared utilities
│   │   │   └── resources/
│   │   │       ├── application.yml
│   │   │       └── db/migration/  # Flyway migrations
│   │   └── test/                  # Unit & integration tests
│   └── pom.xml
├── client/
│   ├── src/
│   │   ├── api/              # API client & endpoints
│   │   ├── components/       # Reusable components
│   │   │   └── ui/          # shadcn/ui components
│   │   ├── pages/           # Route pages
│   │   ├── store/           # Zustand stores
│   │   ├── types/           # TypeScript types
│   │   ├── lib/             # Utilities
│   │   ├── App.tsx          # Router setup
│   │   └── main.tsx         # Entry point
│   ├── index.html
│   ├── package.json
│   └── vite.config.ts
└── README.md
```

## 🔌 API Endpoints

### Authentication (Public)
- `POST /api/v1/auth/register` - User registration
- `POST /api/v1/auth/login` - User login
- `GET /api/v1/auth/me` - Get current user (requires auth)

### Courses (Mixed)
- `GET /api/v1/courses` - List courses (public, with filters)
- `GET /api/v1/courses/{id}` - Get course details (public)
- `GET /api/v1/courses/{id}/lessons` - List course lessons (public for published)

### Student Endpoints (Requires STUDENT role)
- `POST /api/v1/student/courses/{id}/enroll` - Enroll in course
- `GET /api/v1/student/enrollments` - List my enrollments
- `GET /api/v1/student/courses/{id}/progress` - Get course progress
- `PATCH /api/v1/student/lessons/{id}/progress` - Update lesson progress

### Instructor Endpoints (Requires INSTRUCTOR role)
- `GET /api/v1/instructor/courses` - List my courses
- `POST /api/v1/instructor/courses` - Create course
- `PUT /api/v1/instructor/courses/{id}` - Update course
- `DELETE /api/v1/instructor/courses/{id}` - Delete course
- `POST /api/v1/instructor/courses/{id}/lessons` - Create lesson
- `PUT /api/v1/instructor/lessons/{id}` - Update lesson
- `DELETE /api/v1/instructor/lessons/{id}` - Delete lesson

### Admin Endpoints (Requires ADMIN role)
- `GET /api/v1/admin/users` - List all users
- `PATCH /api/v1/admin/users/{id}/role` - Change user role
- `PATCH /api/v1/admin/courses/{id}/publish` - Toggle course publish status
- `DELETE /api/v1/admin/courses/{id}` - Delete any course

### Comments (Requires authentication)
- `GET /api/v1/lessons/{id}/comments` - List lesson comments (public)
- `POST /api/v1/lessons/{id}/comments` - Add comment (authenticated)


## 🔧 Configuration

### Backend Configuration
Edit `server/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/lmsdb}
    username: ${DB_USER:lms}
    password: ${DB_PASSWORD:lms}

app:
  jwt:
    secret: ${JWT_SECRET:your_secret_key_at_least_256_bits}
    expiration: 86400000  # 24 hours
  cors:
    allowed-origins: ${CORS_ORIGIN:http://localhost:5173}
```

### Environment Variables
Create a `.env` file in `/infra` (or use `env.sample`):

```env
POSTGRES_DB=lmsdb
POSTGRES_USER=lms
POSTGRES_PASSWORD=lms
PGPORT=5432
PGADMIN_DEFAULT_EMAIL=admin@local
PGADMIN_DEFAULT_PASSWORD=admin
```

For backend, you can set:
```bash
export DB_URL=jdbc:postgresql://localhost:5432/lmsdb
export DB_USER=lms
export DB_PASSWORD=lms
export JWT_SECRET=your_256_bit_secret_key_here
export CORS_ORIGIN=http://localhost:5173
```




