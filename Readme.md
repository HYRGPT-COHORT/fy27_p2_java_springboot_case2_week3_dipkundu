
# 🐛 Issue Tracking System (ITS)

A **Microservices-based Issue Tracking System** built with Spring Boot, Spring Cloud,
Eureka, OpenFeign, Resilience4j and MySQL — for tracking Projects, Issues, and Users
across independently deployable services.

---

## 📌 Table of Contents

- [Project Overview](#-project-overview)
- [Architecture](#-architecture)
- [Tech Stack](#-tech-stack)
- [Microservices](#-microservices)
- [Prerequisites](#-prerequisites)
- [Database Setup](#-database-setup)
- [How to Run](#-how-to-run)
- [Data Entry Order](#-data-entry-order)
- [Sample Request Bodies](#-sample-request-bodies)
- [API Endpoints](#-api-endpoints)
- [Allowed Field Values](#-allowed-field-values)
- [Service Communication](#-service-communication)
- [Swagger UI](#-swagger-ui)
- [SwaggerConfig Fix — Failed to Fetch](#-swaggerconfig-fix--failed-to-fetch)
- [MySQL Verification Queries](#-mysql-verification-queries)
- [Project Structure](#-project-structure)
- [Common Issues & Fixes](#-common-issues--fixes)
- [Author](#-author)

---

## 📖 Project Overview

The **Issue Tracking System (ITS)** is a backend application built using a
**Microservices Architecture**. It allows teams to manage **Projects**, **Issues**,
and **Users** across separate, independently deployable services.

Each service owns its **MySQL database**, communicates via **OpenFeign**, and
registers itself to a central **Eureka Discovery Server**. **Resilience4j** provides
circuit-breaker fallback when a downstream service is unavailable.

---

## 🏗️ Architecture


┌──────────────────────────────────────────────────┐
│              Eureka Server  :8761                │
│            (Service Registry)                    │
└───────────┬──────────────┬──────────────┬────────┘
│              │              │
▼              ▼              ▼
┌──────────────┐  ┌──────────────┐  ┌──────────────┐
│   project-   │  │    issue-    │  │    user-     │
│   service    │  │    service   │  │   service    │
│   :8081      │  │    :8082     │  │   :8083      │
│  project_db  │  │  issue_db    │  │   user_db    │
└──────┬───────┘  └──────▲───────┘  └──────┬───────┘
│    Feign         │                 │  Feign
└──────────────────┘                 └──────► issue-service
Unknown
- `project-service` → calls `issue-service` via **OpenFeign**
- `user-service` → calls `issue-service` via **OpenFeign**
- All services self-register with **Eureka Server**
- Fallback returns `[]` if downstream service is DOWN (**Resilience4j**)

---

## 🛠️ Tech Stack

| Technology           | Purpose                          |
|----------------------|----------------------------------|
| Java 17              | Programming Language             |
| Spring Boot 3.x      | Application Framework            |
| Spring Cloud 2023    | Microservices Support            |
| Eureka Server/Client | Service Discovery & Registration |
| OpenFeign            | Inter-service REST Communication |
| Resilience4j         | Circuit Breaker / Fallback       |
| Spring Data JPA      | ORM / Database Layer             |
| MySQL 8.x            | Relational Database              |
| Swagger / OpenAPI 3  | API Documentation & Testing      |
| Maven                | Build Tool                       |

---

## 📦 Microservices

| Service          | Port | Database   | Description      |
|------------------|------|------------|------------------|
| eureka-server    | 8761 | —          | Service Registry |
| project-service  | 8081 | project_db | Manage Projects  |
| issue-service    | 8082 | issue_db   | Manage Issues    |
| user-service     | 8083 | user_db    | Manage Users     |

---

## ✅ Prerequisites

- ✔ Java 17+
- ✔ Maven 3.8+
- ✔ MySQL 8.x running on port 3306
- ✔ Spring Tool Suite 4 (STS) or IntelliJ IDEA
- ✔ MySQL Workbench *(optional — for DB verification)*

---

## 🗄️ Database Setup

Run these SQL commands in **MySQL Workbench** before starting any service:

```sql
CREATE DATABASE IF NOT EXISTS project_db;
CREATE DATABASE IF NOT EXISTS issue_db;
CREATE DATABASE IF NOT EXISTS user_db;


Note: Tables are auto-created by Hibernate on first run via
spring.jpa.hibernate.ddl-auto=update


🚀 How to Run
Step 1 — Clone & Build
Bashgit clone https://github.com/yourusername/issue-tracking-system.git
cd issue-tracking-system
mvn clean install -DskipTests

Step 2 — Start Services in This Exact Order
Unknown1️⃣  eureka-server    → wait for: "Started EurekaServerApplication"   :8761
2️⃣  project-service  → wait for: "Started ProjectServiceApplication" :8081
3️⃣  issue-service    → wait for: "Started IssueServiceApplication"   :8082
4️⃣  user-service     → wait for: "Started UserServiceApplication"    :8083


⚠️ Order matters. Issues require both a Project and a User to exist first.

Step 3 — Verify Eureka Dashboard
Open → http://localhost:8761
You should see all 3 services registered:
Unknown✅ PROJECT-SERVICE
✅ ISSUE-SERVICE
✅ USER-SERVICE


📥 Data Entry Order

Issues belong to a Project and are assigned to a User.
Always create in this sequence:




Step
Service
Action
What You Get




1
project-service
POST /api/projects
projectId = 1, 2, 3…


2
user-service
POST /api/users
userId = 1, 2, 3, 4…


3
issue-service
POST /api/issues
Uses projectId + userId


4
MySQL Workbench
Run SELECT queries
Verify all data




📋 Sample Request Bodies
➤ Create Project — project-service POST /api/projects
JSON{
  "projectName": "Website Redesign",
  "description": "Redesign the company website",
  "status": "ACTIVE",
  "startDate": "2024-01-01",
  "endDate": "2024-12-31"
}

JSON{
  "projectName": "Mobile App Development",
  "description": "Build Android and iOS app",
  "status": "ACTIVE",
  "startDate": "2024-02-01",
  "endDate": "2024-10-31"
}

JSON{
  "projectName": "Database Migration",
  "description": "Migrate from Oracle to MySQL",
  "status": "PLANNING",
  "startDate": "2024-03-01",
  "endDate": "2024-06-30"
}


➤ Create User — user-service POST /api/users
JSON{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@its.com",
  "password": "password123",
  "role": "DEVELOPER",
  "status": "ACTIVE"
}

JSON{
  "firstName": "Sarah",
  "lastName": "Smith",
  "email": "sarah.smith@its.com",
  "password": "password123",
  "role": "TESTER",
  "status": "ACTIVE"
}

JSON{
  "firstName": "Mike",
  "lastName": "Johnson",
  "email": "mike.johnson@its.com",
  "password": "password123",
  "role": "ADMIN",
  "status": "ACTIVE"
}

JSON{
  "firstName": "Emily",
  "lastName": "Davis",
  "email": "emily.davis@its.com",
  "password": "password123",
  "role": "PROJECT_MANAGER",
  "status": "ACTIVE"
}


➤ Create Issue — issue-service POST /api/issues
JSON{
  "title": "Login page not loading",
  "description": "Users cannot login from mobile browser",
  "status": "OPEN",
  "priority": "HIGH",
  "projectId": 1,
  "assigneeId": 1,
  "reporterId": 3,
  "createdDate": "2024-01-15"
}

JSON{
  "title": "Payment gateway timeout",
  "description": "Payment fails after 30 seconds",
  "status": "IN_PROGRESS",
  "priority": "CRITICAL",
  "projectId": 1,
  "assigneeId": 2,
  "reporterId": 3,
  "createdDate": "2024-01-16"
}

JSON{
  "title": "Update user profile page UI",
  "description": "Profile page needs new design",
  "status": "OPEN",
  "priority": "LOW",
  "projectId": 2,
  "assigneeId": 1,
  "reporterId": 4,
  "createdDate": "2024-01-17"
}

JSON{
  "title": "Fix broken search filter",
  "description": "Search filter not working for dates",
  "status": "RESOLVED",
  "priority": "MEDIUM",
  "projectId": 1,
  "assigneeId": 2,
  "reporterId": 1,
  "createdDate": "2024-01-18"
}


📡 API Endpoints
🔷 project-service — Port 8081



Method
Endpoint
Description


POST
/api/projects
Create a new project


GET
/api/projects
Get all projects


GET
/api/projects/{id}
Get project by ID


PUT
/api/projects/{id}
Update project


DELETE
/api/projects/{id}
Delete project


GET
/api/projects/{id}/issues
Get all issues for a project



🔷 issue-service — Port 8082



Method
Endpoint
Description


POST
/api/issues
Create a new issue


GET
/api/issues
Get all issues


GET
/api/issues/{id}
Get issue by ID


GET
/api/issues/project/{projectId}
Get issues by project


GET
/api/issues/assignee/{assigneeId}
Get issues by assignee


GET
/api/issues/status/{status}
Get issues by status


GET
/api/issues/priority/{priority}
Get issues by priority


PUT
/api/issues/{id}
Update issue


DELETE
/api/issues/{id}
Delete issue


🔷 user-service — Port 8083

Method
Endpoint
Description

POST
/api/users
Create a new user


GET
/api/users
Get all users


GET
/api/users/{id}
Get user by ID


GET
/api/users/email/{email}
Get user by email


GET
/api/users/role/{role}
Get users by role


GET
/api/users/status/{status}
Get users by status


GET
/api/users/{id}/issues
Get issues assigned to user


PUT
/api/users/{id}
Update user


DELETE
/api/users/{id}
Delete user



🔗 Service Communication
Unknownuser-service ──── Feign ────► issue-service
  GET /api/users/{id}/issues
  → calls → GET /api/issues/assignee/{assigneeId}
  → if issue-service DOWN → returns [] (fallback) ✅

project-service ── Feign ───► issue-service
  GET /api/projects/{id}/issues
  → calls → GET /api/issues/project/{projectId}
  → if issue-service DOWN → returns [] (fallback) ✅

Circuit Breaker via Resilience4j — fallback activates when:

Target service is DOWN
Connection timeout (5 seconds)
Read timeout (5 seconds)


📖 Swagger UI

Service URL

project-service
http://localhost:8081/swagger-ui.html


issue-service
http://localhost:8082/swagger-ui.html


user-service
http://localhost:8083/swagger-ui.html


Eureka Dashboard
http://localhost:8761




🔧 SwaggerConfig Fix — Failed to Fetch
Root Cause
Unknownproject-service SwaggerConfig.java → http://10.31.103.245:8081  ❌
issue-service   SwaggerConfig.java → http://10.31.103.245:8082  ❌

Swagger UI runs in your BROWSER.
The browser fetches requests to 10.31.103.245 — your WiFi/LAN IP.
WiFi IP can change OR firewall can block it → "Failed to fetch" ❌

FIX: Always use localhost — it is always stable on your machine ✅

Fix — project-service SwaggerConfig.java
Path in STS:
Unknownproject-service → src/main/java → com.its.projectservice.config → SwaggerConfig.java

Replace entire file contents with:
Javapackage com.its.projectservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Project Service API")
                .version("1.0.0")
                .description("Issue Tracking System - Project Service"))
            .servers(List.of(
                new Server()
                    .url("http://localhost:8081")        // ✅ localhost — NOT 10.x.x.x
                    .description("Local Development Server")
            ));
    }
}

Fix — issue-service SwaggerConfig.java
Path in STS:
Unknownissue-service → src/main/java → com.its.issueservice.config → SwaggerConfig.java

Replace entire file contents with:
Javapackage com.its.issueservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Issue Service API")
                .version("1.0.0")
                .description("Issue Tracking System - Issue Service"))
            .servers(List.of(
                new Server()
                    .url("http://localhost:8082")        // ✅ localhost — NOT 10.x.x.x
                    .description("Local Development Server")
            ));
    }
}

Restart Both Services After Fix
UnknownSTS Boot Dashboard:

1️⃣  Right-click project-service → Stop → wait 5s → Start
    → Wait for: "Started ProjectServiceApplication" ✅

2️⃣  Right-click issue-service → Stop → wait 5s → Start
    → Wait for: "Started IssueServiceApplication" ✅

3️⃣  Verify in browser:
    http://localhost:8081/swagger-ui.html → curl shows localhost:8081 ✅
    http://localhost:8082/swagger-ui.html → curl shows localhost:8082 ✅


🔍 MySQL Verification Queries
SQL-- Check all projects
SELECT * FROM project_db.projects;

-- Check all users
SELECT * FROM user_db.users;

-- Check all issues
SELECT * FROM issue_db.issues;

-- Check issues joined with project name and assignee full name
SELECT
    i.id,
    i.title,
    i.status,
    i.priority,
    p.project_name,
    CONCAT(u.first_name, ' ', u.last_name) AS assigned_to
FROM issue_db.issues i
JOIN project_db.projects p ON i.project_id = p.id
JOIN user_db.users u ON i.assignee_id = u.id;


📁 Project Structure
Unknownissue-tracking-system/
├── eureka-server/
│   └── src/main/java/com/its/eurekaserver/
│       └── EurekaServerApplication.java
│
├── project-service/
│   └── src/main/java/com/its/projectservice/
│       ├── ProjectServiceApplication.java
│       ├── config/      → SwaggerConfig.java
│       ├── controller/  → ProjectController.java
│       ├── service/     → ProjectService.java
│       ├── repository/  → ProjectRepository.java
│       ├── model/       → Project.java
│       ├── dto/         → ProjectRequestDTO.java
│       │                   ProjectResponseDTO.java
│       └── client/      → IssueServiceClient.java
│                           IssueServiceClientFallback.java
│
├── issue-service/
│   └── src/main/java/com/its/issueservice/
│       ├── IssueServiceApplication.java
│       ├── config/      → SwaggerConfig.java
│       ├── controller/  → IssueController.java
│       ├── service/     → IssueService.java
│       ├── repository/  → IssueRepository.java
│       ├── model/       → Issue.java
│       └── dto/         → IssueRequestDTO.java
│                           IssueResponseDTO.java
│
└── user-service/
    └── src/main/java/com/its/userservice/
        ├── UserServiceApplication.java
        ├── config/      → SwaggerConfig.java
        ├── controller/  → UserController.java
        ├── service/     → UserService.java
        ├── repository/  → UserRepository.java
        ├── model/       → User.java
        ├── dto/         → UserRequestDTO.java
        │                   UserResponseDTO.java
        └── client/      → IssueServiceClient.java
                            IssueServiceClientFallback.java

👨‍💻 Author
Project  : Issue Tracking System (ITS)
Type     : Microservices — Academic / Training Project
Backend  : Spring Boot 3.x + Spring Cloud 2023
Database : MySQL 8.x
Tools    : STS 4, MySQL Workbench, Swagger UI