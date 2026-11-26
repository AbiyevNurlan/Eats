# Eats — Restaurant Management Platform

[![CI](https://github.com/AbiyevNurlan/Eats/actions/workflows/ci.yml/badge.svg)](https://github.com/AbiyevNurlan/Eats/actions/workflows/ci.yml) ![License: MIT](https://img.shields.io/badge/license-MIT-blue)

A full-stack restaurant management web application built with **Spring Boot 3.5.4** and **Java 21**. The platform serves two distinct audiences: a polished customer-facing frontend for browsing menus, making reservations, and reading blog posts, and a protected admin dashboard for complete back-office management of the restaurant's operations.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API Reference](#api-reference)
- [Security Model](#security-model)
- [Project Structure](#project-structure)

---

## Features

### Customer-Facing (Public)

- **Home page** — hero section, featured menu items, live statistics, and recent blog posts
- **Full menu** — items organized by category (appetizers, mains, desserts, drinks, wine)
- **Table reservations** — authenticated users can browse available tables and submit reservations in real time
- **Blog** — slug-based URL articles with category filtering
- **Contact form** — messages stored to DB and surfaced in the admin dashboard
- **Authentication** — local email/password registration + **Google OAuth2** single sign-on; new OAuth2 users are auto-provisioned as `ROLE_USER`

### Admin Dashboard (`/admin/**`)

- **Dashboard overview** — today's reservations, unread messages, pending confirmations, and aggregate totals at a glance
- **Blog management** — full CRUD with category assignment
- **Menu management** — full CRUD with price, subcategory, and featured-item flag
- **Chef profiles** — manage team member cards displayed on the About page
- **Table management** — define tables with capacity, location, and `AVAILABLE / RESERVED / OCCUPIED` status; QR codes are auto-generated for each table on creation
- **Reservation management** — view all reservations, filter pending, confirm or delete entries
- **Contact inbox** — view all messages, filter unread, mark as read
- **Statistics editor** — update happy consumers count, menu item count, staff count, monthly revenue figures (Jan–Dec), and average check for the live dashboard revenue chart

### Additional

- **QR codes** — every restaurant table has a unique QR code generated via Google ZXing that links customers directly to the menu
- **WebSocket** foundation — `Message` entity, repository, and service in place for a real-time chat or notification feature
- **Spring Actuator** — `/actuator/health`, `/actuator/metrics`, `/actuator/info` exposed for ops monitoring

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.5.4 |
| Security | Spring Security 6 + OAuth2 Client (Google) |
| Persistence | Spring Data JPA / Hibernate, PostgreSQL |
| Templating | Thymeleaf + `thymeleaf-extras-springsecurity6` |
| Build | Gradle |
| QR Generation | Google ZXing 3.5.1 |
| Real-time | Spring WebSocket |
| Monitoring | Spring Boot Actuator |
| Dev tooling | Lombok, Spring DevTools |
| Frontend | Bootstrap 5, AOS animations, Bootstrap Datepicker |

---

## Architecture

```
┌──────────────────────────────────────────────┐
│                  Browser                     │
└────────────┬───────────────────┬─────────────┘
             │ /                  │ /admin/**
             ▼                   ▼
   ┌─────────────────┐  ┌────────────────────┐
   │ Frontend Chain  │  │  Admin Chain       │
   │  (Order 2)      │  │  (Order 1)         │
   │  Public + OAuth2│  │  ROLE_ADMIN only   │
   └────────┬────────┘  └────────┬───────────┘
            │                    │
            ▼                    ▼
   ┌──────────────────────────────────────────┐
   │              Controllers                 │
   │  HomeController  │  DashboardController  │
   │  AuthController  │  Blog/Menu/Chef/...   │
   │  Reservation     │  REST: /api/**        │
   └────────────────────┬─────────────────────┘
                        │
            ┌───────────▼───────────┐
            │       Services        │
            │  BlogService          │
            │  MenuService          │
            │  ReservationService   │
            │  QrCodeService        │
            │  StatisticService     │
            │  ... (interface/impl) │
            └───────────┬───────────┘
                        │
            ┌───────────▼───────────┐
            │    Spring Data JPA    │
            │    Repositories       │
            └───────────┬───────────┘
                        │
            ┌───────────▼───────────┐
            │      PostgreSQL       │
            └───────────────────────┘
```

**Dual `SecurityFilterChain`** — the admin chain (`@Order(1)`) intercepts `/admin/**` exclusively, keeping the admin login flow completely isolated from the customer-facing chain. This prevents privilege-escalation edge cases that arise from a single shared filter chain.

**`@ControllerAdvice` GlobalModelAttributes** — injects `messageCount` and `pendingReservations` into every dashboard model automatically, avoiding repetition across dashboard controllers.

**Service layer interface/impl pattern** — every domain service is defined by an interface with a single `impl/` class, enabling easy unit testing and future substitution.

---

## Getting Started

### Prerequisites

- Java 21+
- PostgreSQL 14+
- Gradle 8+ (or use the included `gradlew` wrapper)
- A Google OAuth2 client ID and secret (optional — local login works without it)

### 1. Clone the repository

```bash
git clone https://github.com/<AbiyevNurlan>/eats.git
cd eats
```

### 2. Create the database

```sql
CREATE DATABASE "Eats";
```

### 3. Configure the application

Copy `src/main/resources/application.properties` and fill in your values (see [Configuration](#configuration)).

### 4. Run

```bash
./gradlew bootRun
```

The application starts on `http://localhost:8080`.

### Default admin credentials

On first startup, an admin account is automatically created:

| Field | Value |
|---|---|
| Email | `admin@eats.az` |
| Password | `admin123` |

> **Change this password immediately in production.**

---

## Configuration

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/Eats
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD

# JPA
spring.jpa.hibernate.ddl-auto=update

# Google OAuth2 (optional)
spring.security.oauth2.client.registration.google.client-id=YOUR_GOOGLE_CLIENT_ID
spring.security.oauth2.client.registration.google.client-secret=YOUR_GOOGLE_CLIENT_SECRET
```

---

## API Reference

All REST endpoints are under `/api/**` and require `ROLE_ADMIN`.

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/menus` | List all menu items |
| `GET` | `/api/menus/{id}` | Get menu item by ID |
| `GET` | `/api/menus/category/{cat}` | Get menu items by category |
| `POST` | `/api/menus` | Create menu item |
| `PUT` | `/api/menus/{id}` | Update menu item |
| `DELETE` | `/api/menus/{id}` | Delete menu item |
| `GET` | `/api/reservations` | List all reservations |
| `POST` | `/api/reservations` | Create reservation |
| `PUT` | `/api/reservations/confirm/{id}` | Confirm reservation |
| `DELETE` | `/api/reservations/{id}` | Delete reservation |
| `GET` | `/api/chefs` | List all chefs |
| `POST` | `/api/chefs` | Add chef |
| `PUT` | `/api/chefs/{id}` | Update chef |
| `DELETE` | `/api/chefs/{id}` | Delete chef |
| `GET` | `/api/statistics` | Get statistics |
| `PUT` | `/api/statistics` | Update statistics |
| `POST` | `/api/contacts` | Submit contact message |
| `GET` | `/api/contacts` | List all contact messages |
| `PUT` | `/api/contacts/mark-read/{id}` | Mark message as read |

---

## Security Model

| Role | Access |
|---|---|
| Anonymous | Public pages: `/`, `/about`, `/menu`, `/contact`, `/blog/**`, `/login`, `/register` |
| `ROLE_USER` | All public pages + `/reservation/**`, `/profile/**`, `/my-reservations/**` |
| `ROLE_ADMIN` | Everything above + `/admin/**` and `/api/**` |

- Passwords are hashed with **BCrypt**
- Google OAuth2 users are auto-registered as `ROLE_USER` on first login
- Admin OAuth2 users retain their stored `ROLE_ADMIN` on subsequent logins
- Unauthenticated access to protected admin routes redirects to `/login`
- Forbidden access renders a custom `/403` page

---

## Project Structure

```
src/
└── main/
    ├── java/az/edu/itbrains/eats/
    │   ├── config/          # Security, WebSocket configuration
    │   ├── controller/      # MVC controllers (admin + frontend)
    │   │   └── rest/        # REST API controllers
    │   ├── dto/             # Data Transfer Objects
    │   ├── entity/          # JPA entities
    │   ├── repository/      # Spring Data JPA repositories
    │   ├── service/         # Service interfaces
    │   │   └── impl/        # Service implementations
    │   └── EatsApplication.java
    └── resources/
        ├── application.properties
        ├── static/
        │   ├── admin/       # Admin dashboard assets
        │   └── frontend/    # Customer frontend assets
        └── templates/
            ├── frontend/    # Customer-facing Thymeleaf templates
            ├── dashboard/   # Admin dashboard templates
            └── layouts/     # Shared layout fragments
```

---

## License

This project is licensed under the MIT License.
