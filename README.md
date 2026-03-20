# Job Portal System (Naukri-style)

Production-style full-stack Job Portal with:
- Backend: Spring Boot 3 + JWT + MySQL
- Frontend: React + Vite + Tailwind CSS
- Roles: Admin, Recruiter, Candidate

## Auto-execution status (already done)

- Frontend dependencies installed in [frontend](frontend)
- Frontend production build verified successfully (`npm run build`)
- Docker compose warning fixed in [docker-compose.yml](docker-compose.yml)

Environment blockers found on this machine:
- Docker Desktop engine is not running (MySQL container could not start)
- Maven is not installed (`mvn` not found)
- Installed Java is 11, but Spring Boot 3 requires Java 17+

## 1) Project Setup

## Folder Layout

- backend/ (Spring Boot API)
- frontend/ (React app)
- schema.sql (DB schema reference)
- docker-compose.yml (MySQL service)

## Backend Stack
- Spring Web, Spring Data JPA, Spring Security, Validation, Java Mail
- JWT auth (stateless)
- Role-based authorization
- Global exception handling
- DTO + Service + Controller layered design

## Frontend Stack
- React + Vite
- React Router
- Axios
- Tailwind CSS
- Protected routes + role-aware UI

---

## 2) Database Schema

Tables:
- users(id, name, email, password, role)
- jobs(id, title, description, location, salary, recruiter_id, created_at)
- applications(id, user_id, job_id, status, applied_date)
- resumes(id, user_id, file_url)

See schema.sql for full SQL.

---

## 3) Backend Implementation (already created)

Key packages:
- entity: User, Job, Application, Resume, enums
- repository: JPA repositories
- dto: auth/job/application/resume/user DTOs
- service: business logic (Auth, Job, Application, Resume, User, Email)
- controller: REST APIs
- security: JWT + filter + user details
- exception: global error handling
- config: security/cors/static files/seeder

### Important APIs

Auth:
- POST /api/auth/register
- POST /api/auth/login

Jobs:
- GET /api/jobs (with pagination/filter/sort)
- GET /api/jobs/{id}
- GET /api/jobs/recruiter/my-jobs
- POST /api/jobs (Recruiter)
- PUT /api/jobs/{id} (Recruiter)
- DELETE /api/jobs/{id} (Recruiter/Admin)

Applications:
- POST /api/applications (Candidate apply)
- GET /api/applications/candidate
- GET /api/applications/recruiter
- PATCH /api/applications/{id}/status (Recruiter)
- DELETE /api/applications/{id}

Resume:
- POST /api/resumes/upload (Candidate)

Admin:
- GET /api/admin/users
- DELETE /api/admin/users/{id}
- DELETE /api/admin/jobs/{id}

---

## 4) Frontend Implementation (already created)

Pages:
- /login, /register
- /dashboard (role-based)
- /jobs
- /jobs/:id
- /jobs/:id/apply
- /recruiter
- /admin

Features implemented:
- JWT storage + axios auth interceptor
- Protected routes by role
- Job search filters (keyword/location/salary)
- Job pagination
- Resume file upload during apply
- Candidate application status tracking
- Recruiter application status updates
- Admin user management

---

## 5) Connect Frontend with Backend

Already configured in frontend/src/api/axiosClient.js:
- baseURL: http://localhost:8080/api

CORS enabled in backend for:
- http://localhost:5173

---

## 6) Run in VS Code

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+
- Docker Desktop (optional for MySQL)
- MySQL (if not using docker)

## Step A: Start MySQL
Option 1 (Docker):
- docker compose up -d

Option 2 (Local MySQL):
- create database job_portal_db
- update credentials in backend/src/main/resources/application.yml

## Step B: Run Backend
From backend/:
- mvn spring-boot:run

Backend starts at:
- http://localhost:8080

Default seeded admin:
- email: admin@jobportal.com
- password: Admin@123

## Step C: Run Frontend
From frontend/:
- npm install
- npm run dev

Frontend starts at:
- http://localhost:5173

---

## 7) Production-Readiness Notes (resume-friendly)

Implemented:
- Clean layered architecture (Controller -> Service -> Repository)
- DTO-based API contracts
- JWT + RBAC
- Input validation + global exception handling
- Basic logging
- Email notification on application
- File upload handling for resumes
- Search + pagination + sorting

Recommended next upgrades:
- Refresh token flow
- Swagger/OpenAPI docs
- Unit + integration tests
- Flyway DB migrations
- Redis caching for searches
- S3 for resume storage
- CI/CD pipeline + Dockerization of backend/frontend
