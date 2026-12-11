# Event Management & Registration Platform

A full-stack web application that enables organizations to create, publish, manage, and monitor events with customizable landing pages, dynamic registration forms, ticket categories, and participant management.

The platform provides a centralized dashboard for event organizers and a public registration experience for participants.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Key Features](#key-features)
- [Technology Stack](#technology-stack)
- [Project Architecture](#project-architecture)
- [Application Modules](#application-modules)
- [Database Design](#database-design)
- [Getting Started](#getting-started)
- [Backend Configuration](#backend-configuration)
- [Frontend Configuration](#frontend-configuration)
- [Running the Application](#running-the-application)
- [API Documentation](#api-documentation)
- [Registration Workflow](#registration-workflow)
- [Security](#security)
- [Error Handling and Validation](#error-handling-and-validation)
- [Testing](#testing)
- [Future Enhancements](#future-enhancements)
- [Author](#author)

---

## Project Overview

The Event Management & Registration Platform is designed to simplify the complete event management process.

Organizations can register and log in to their accounts, create events, configure ticket categories, build custom registration forms, design event landing pages, and manage participants.

Participants can view published events, register using dynamic forms, receive email confirmations, and retrieve their registration details using a unique registration code.

The application follows a frontend-backend architecture, with a React-based user interface communicating with a Spring Boot REST API backed by PostgreSQL.

### Main Objectives

- Simplify event creation and management.
- Provide organization-specific dashboards.
- Allow organizers to customize event landing pages.
- Support dynamic registration forms.
- Manage ticket capacity and registration availability.
- Automate participant confirmation and cancellation emails.
- Provide participant search, filtering, and CSV export.
- Display event registration statistics.

---

## Key Features

### 1. Organization Authentication

- Organization registration and login.
- Secure password hashing using BCrypt.
- JWT-based authentication.
- Protected organization dashboard.
- Organization-specific event management.
- Server-side organization ownership validation.

### 2. Dashboard

The dashboard provides an overview of event activities.

- Total number of events.
- Published events.
- Draft events.
- Total registrations.
- Upcoming events.
- Past events.
- Recent participant registrations.

### 3. Event Management

Organizations can:

- Create new events.
- Update event information.
- View event details.
- Publish events.
- Unpublish events.
- Close events.
- Delete events when related records permit deletion.

Event information includes:

- Event title.
- Description.
- Venue.
- Start date and time.
- End date and time.
- Cover image URL.
- Event status.
- Unique public event slug.

Supported event statuses:

- `DRAFT`
- `PUBLISHED`
- `UNPUBLISHED`
- `CLOSED`

### 4. Event Landing Page Builder

Organizers can customize the public-facing event landing page.

Customization options include:

- Hero title.
- Hero subtitle.
- Hero description.
- Banner image URL.
- Primary color.
- Secondary color.
- Background color.
- Font family.
- Landing page template.

Supported landing page sections:

- About
- Schedule
- Speakers
- Sponsors
- Venue
- FAQ
- Contact
- Highlights

Organizers can:

- Add sections.
- Edit section content.
- Enable or disable sections.
- Delete sections.
- Change section display order.
- Preview the public landing page.

### 5. Dynamic Registration Form Builder

Organizers can create customized registration forms for individual events.

Supported field types:

| Field Type | Description |
|---|---|
| SHORT_TEXT | Single-line text |
| LONG_TEXT | Multi-line text |
| EMAIL | Email address |
| PHONE | Phone number |
| NUMBER | Numeric input |
| DROPDOWN | Dropdown selection |
| RADIO | Single-choice selection |
| CHECKBOX | Multiple-choice selection |
| DATE | Date input |

Form configuration includes:

- Custom field labels.
- Unique field keys.
- Required or optional fields.
- Placeholder text.
- Dropdown, radio, and checkbox options.
- Display order.
- Validation regular expressions.

Submitted custom field values are stored and can be retrieved by the event organizer.

### 6. Ticket Category Management

Organizations can create multiple ticket categories for an event.

Each ticket category supports:

- Category name.
- Description.
- Total ticket quantity.
- Registered ticket count.
- Remaining ticket quantity.
- Registration start date.
- Registration end date.

The system automatically tracks ticket availability.

Key validations:

- Ticket quantity must be positive.
- Registration dates must be valid.
- Duplicate category names are prevented within an event.
- Ticket quantity cannot be reduced below the number already registered.
- Categories with existing registrations cannot be deleted.
- Registration is prevented when the category is unavailable or sold out.

**Note:** The current implementation supports free ticket registration. Online payment processing is not included.

### 7. Public Event Registration

Participants do not need an organization account to register for published events.

The public registration process supports:

- Public event details.
- Dynamic registration forms.
- Ticket category selection.
- Participant name.
- Participant email.
- Participant phone number.
- Custom registration field values.
- Unique registration codes.
- Registration confirmation.

The system validates:

- Event publication status.
- Event date availability.
- Registration date range.
- Ticket category availability.
- Remaining ticket quantity.
- Required form fields.

### 8. Registration Management

Organizers can:

- View registrations for their events.
- Retrieve registration information.
- Cancel registrations.
- Track registration status.
- View submitted custom form values.

Registration statuses include:

- `CONFIRMED`
- `CANCELLED`

When a registration is cancelled, the ticket category's registered count is updated accordingly.

### 9. Participant Management

The participant management module provides:

- Participant listing.
- Search by participant name.
- Search by email.
- Filter by registration status.
- Filter by ticket category.
- Participant details.
- CSV export.

CSV export allows organizers to download participant information for reporting and record keeping.

### 10. Event Statistics

Organizers can view event-level registration statistics.

Statistics include:

- Total registrations.
- Confirmed registrations.
- Cancelled registrations.
- Total ticket capacity.
- Registered seats.
- Remaining seats.
- Registration percentage.
- Category-wise ticket statistics.

### 11. Email Notifications

The application integrates Gmail SMTP for transactional email notifications.

Email notifications include:

- Registration confirmation.
- Registration cancellation.
- Event publication status changes.

Email sending is handled through Spring application events and transactional event listeners.

---

## Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring WebMVC | REST API development |
| Spring Data JPA | Database operations |
| Spring Security | Application security |
| JWT | Token-based authentication |
| BCrypt | Password hashing |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Maven | Dependency management |
| Jakarta Validation | Request validation |
| JavaMail / Spring Mail | Email notifications |
| JJWT 0.12.6 | JWT implementation |

### Frontend

| Technology | Purpose |
|---|---|
| React.js | User interface |
| Vite | Frontend development and build tool |
| React Router DOM | Client-side routing |
| Axios | HTTP requests |
| Lucide React | Icons |
| CSS3 | Styling and responsive layout |
| JavaScript ES6+ | Application logic |

### Development Tools

- Spring Tool Suite (STS)
- Visual Studio Code
- PostgreSQL
- pgAdmin
- Postman
- Git
- GitHub
- Chrome Developer Tools

---

## Project Architecture

The application follows a layered backend architecture.

```text
                 React Frontend
                       |
                       | HTTP / REST API
                       |
                 Axios API Client
                       |
                       |
              Spring Boot Backend
                       |
          ---------------------------
          |            |            |
      Controller    Security     Validation
          |
       Service Layer
          |
      Repository Layer
          |
       JPA / Hibernate
          |
       PostgreSQL
          |
      Email Integration
        (Gmail SMTP)
```

### Backend Layer Responsibilities

**Controller Layer**
- Handles HTTP requests.
- Receives request data.
- Returns API responses.
- Applies authentication and authorization requirements.

**Service Layer**
- Implements business logic.
- Validates event and registration operations.
- Enforces organization ownership.
- Manages ticket availability.
- Coordinates database operations.

**Repository Layer**
- Provides database access through Spring Data JPA.
- Executes queries and filtering operations.

**Entity Layer**
- Defines database entities and relationships.

**DTO Layer**
- Separates API request and response structures from database entities.

**Security Layer**
- Handles JWT authentication.
- Extracts the authenticated organization.
- Protects organization-specific endpoints.

---

## Project Architecture and Folder Structure

```text
Event-Management-Platform/
│
├── .gitignore
├── README.md
│
├── event-platform-backend/
│   │
│   ├── pom.xml
│   ├── mvnw
│   ├── mvnw.cmd
│   │
│   └── src/
│       ├── main/
│       │   ├── java/com/eventplatform/
│       │   │
│       │   └── resources/
│       │       └── application.properties
│       │
│       └── test/
│           └── java/com/eventplatform/
│
└── event-platform-frontend/
    │
    ├── package.json
    ├── package-lock.json
    ├── index.html
    ├── vite.config.js
    ├── .env.example
    │
    └── src/
        ├── components/
        ├── context/
        ├── layouts/
        ├── pages/
        │   ├── auth/
        │   ├── dashboard/
        │   ├── events/
        │   ├── participants/
        │   └── public/
        │
        ├── services/
        ├── utils/
        ├── App.jsx
        ├── main.jsx
        └── styles.css
```

---

## Database Design

The application uses PostgreSQL for persistent data storage.

### Main Database Entities

| Entity | Responsibility |
|---|---|
| Organization | Stores organization accounts |
| Event | Stores event details |
| TicketCategory | Stores ticket category and capacity information |
| Registration | Stores participant registrations |
| RegistrationFormField | Stores dynamic registration form fields |
| RegistrationFieldValue | Stores submitted custom field values |
| EventLandingPage | Stores landing page configuration |
| LandingPageSection | Stores landing page sections |

### Important Relationships

- One organization can create multiple events.
- One event can have multiple ticket categories.
- One event can have multiple registrations.
- One event can have multiple registration form fields.
- One registration can have multiple custom field values.
- One event has a landing page.
- One landing page can have multiple sections.

### Database Name

```text
event_platform_db
```

---

## Getting Started

Follow these instructions to run the project locally.

### Prerequisites

Install the following software:

| Software | Required Version |
|---|---|
| Java JDK | 21 |
| Maven | Included Maven Wrapper |
| Node.js | 22 or compatible version |
| npm | Included with Node.js |
| PostgreSQL | 15 or newer recommended |
| Git | Latest stable version |

Verify your installations:

```bash
java -version
node -v
npm -v
git --version
```

---

## Backend Configuration

### 1. Create PostgreSQL Database

Open pgAdmin or PostgreSQL terminal and execute:

```sql
CREATE DATABASE event_platform_db;
```

### 2. Navigate to Backend

```bash
cd event-platform-backend
```

### 3. Configure Environment Variables

The backend uses environment variables for database credentials, JWT signing, and email configuration.

Configure the following variables in your operating system or IDE run configuration:

| Variable | Description |
|---|---|
| DB_URL | PostgreSQL JDBC connection URL |
| DB_USERNAME | PostgreSQL username |
| DB_PASSWORD | PostgreSQL password |
| JWT_SECRET | Secret key used for JWT signing |
| MAIL_USERNAME | Gmail account used for notifications |
| MAIL_PASSWORD | Gmail App Password |

Example configuration:

```text
DB_URL=jdbc:postgresql://localhost:5432/event_platform_db
DB_USERNAME=postgres
DB_PASSWORD=your_database_password
JWT_SECRET=your_base64_encoded_secret
MAIL_USERNAME=your_email@gmail.com
MAIL_PASSWORD=your_gmail_app_password
```

Use a securely generated JWT secret suitable for the configured signing algorithm.

For Gmail SMTP, enable 2-Step Verification and generate an App Password. Do not use your regular Gmail password.

**Important:** Never commit real credentials, API keys, JWT secrets, or passwords to GitHub.

### 4. Application Properties

The backend uses `src/main/resources/application.properties`.

The main configuration includes:

```properties
spring.application.name=event-platform-backend

server.port=8080

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/event_platform_db}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.datasource.driver-class-name=org.postgresql.Driver

jwt.secret=${JWT_SECRET}
jwt.expiration=86400000

spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=${MAIL_USERNAME}
spring.mail.password=${MAIL_PASSWORD}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

The complete configuration may contain additional settings.

### 5. Run Backend

Using Maven Wrapper on Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Alternatively, from STS:

1. Import `event-platform-backend` as an Existing Maven Project.
2. Wait for Maven dependencies to finish downloading.
3. Open `EventPlatformBackendApplication.java`.
4. Right-click the file.
5. Select **Run As → Spring Boot App**.

The backend starts at:

```text
http://localhost:8080
```

---

## Frontend Configuration

### 1. Navigate to Frontend

Open another terminal:

```bash
cd event-platform-frontend
```

### 2. Install Dependencies

```bash
npm install
```

### 3. Configure Backend API URL

Open:

```text
src/services/api.js
```

Make sure the API base URL points to the running Spring Boot backend.

For local development, use:

```text
http://localhost:8080
```

If the backend runs on another machine, configure its reachable address instead.

### 4. Start Frontend

```bash
npm run dev
```

The frontend is available at:

```text
http://localhost:5173
```

### 5. Create Production Build

```bash
npm run build
```

The production build is generated in the `dist` directory.

To preview the production build locally:

```bash
npm run preview
```

---

## Running the Application

Start both applications:

| Application | Local URL |
|---|---|
| React Frontend | http://localhost:5173 |
| Spring Boot Backend | http://localhost:8080 |
| PostgreSQL | localhost:5432 |

### Recommended Startup Order

1. Start PostgreSQL.
2. Start the Spring Boot backend.
3. Confirm the backend starts successfully.
4. Start the React frontend.
5. Open the frontend in your browser.
6. Register an organization account.
7. Log in and start creating events.

---

## API Documentation

The backend exposes REST APIs under the `/api` base path.

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register organization |
| POST | `/api/auth/login` | Organization login |
| GET | `/api/organizations/me` | Get logged-in organization |

### Dashboard API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/dashboard` | Get organization dashboard |

### Event APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/events` | Create event |
| GET | `/api/events` | List organization events |
| GET | `/api/events/{eventId}` | Get event details |
| PUT | `/api/events/{eventId}` | Update event |
| DELETE | `/api/events/{eventId}` | Delete event |
| PATCH | `/api/events/{eventId}/status` | Update event status |

### Public Event APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/public/events/{slug}` | Get published event |
| GET | `/api/public/events/{slug}/landing-page` | Get public landing page |

### Ticket Category APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/events/{eventId}/ticket-categories` | Create ticket category |
| GET | `/api/events/{eventId}/ticket-categories` | List ticket categories |
| GET | `/api/events/{eventId}/ticket-categories/{ticketCategoryId}` | Get category |
| PUT | `/api/events/{eventId}/ticket-categories/{ticketCategoryId}` | Update category |
| DELETE | `/api/events/{eventId}/ticket-categories/{ticketCategoryId}` | Delete category |

### Registration Form APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/events/{eventId}/registration-form/fields` | Add form field |
| GET | `/api/events/{eventId}/registration-form/fields` | Get form fields |
| PUT | `/api/events/{eventId}/registration-form/fields/{fieldId}` | Update form field |
| DELETE | `/api/events/{eventId}/registration-form/fields/{fieldId}` | Delete form field |
| GET | `/api/public/events/{eventId}/registration-form` | Get public registration form |

### Registration APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/public/events/{eventId}/registrations` | Register participant |
| GET | `/api/public/registrations/{registrationCode}` | Retrieve registration |
| GET | `/api/events/{eventId}/registrations` | List event registrations |
| PATCH | `/api/registrations/{registrationCode}/cancel` | Cancel registration |

### Participant APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events/{eventId}/participants` | List and search participants |
| GET | `/api/events/{eventId}/participants/export` | Export participants as CSV |

Participant listing supports query parameters:

```text
search
status
ticketCategoryId
```

Example:

```http
GET /api/events/4/participants?search=Rahul&status=CONFIRMED
```

### Registration Field Value API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events/{eventId}/registrations/{registrationId}/custom-fields` | Get submitted custom field values |

### Landing Page APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events/{eventId}/landing-page` | Get landing page |
| PUT | `/api/events/{eventId}/landing-page` | Update landing page |
| POST | `/api/events/{eventId}/landing-page/sections` | Add section |
| PUT | `/api/events/{eventId}/landing-page/sections/{sectionId}` | Update section |
| DELETE | `/api/events/{eventId}/landing-page/sections/{sectionId}` | Delete section |
| PUT | `/api/events/{eventId}/landing-page/sections/reorder` | Reorder sections |

### Event Statistics API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/events/{eventId}/statistics` | Get event statistics |

**Authentication:** Organization-protected endpoints require a valid JWT access token in the request header:

```http
Authorization: Bearer YOUR_JWT_TOKEN
```

Public event and registration endpoints do not require organization authentication.

---

## Registration Workflow

The typical participant registration process is:

```text
Organization Login
        |
        v
Create Event
        |
        v
Configure Ticket Categories
        |
        v
Build Registration Form
        |
        v
Customize Landing Page
        |
        v
Publish Event
        |
        v
Participant Opens Public Event
        |
        v
Selects Ticket Category
        |
        v
Completes Registration Form
        |
        v
Backend Validates Registration
        |
        v
Registration Saved
        |
        v
Ticket Quantity Updated
        |
        v
Unique Registration Code Generated
        |
        v
Confirmation Email Sent
```

---

## Security

The application implements several security mechanisms:

- JWT-based authentication.
- BCrypt password hashing.
- Stateless Spring Security configuration.
- Protected organization endpoints.
- Organization ownership checks on server-side operations.
- Public access restricted to intended public event and registration endpoints.
- Input validation through Jakarta Validation.
- Environment-based configuration for sensitive credentials.

Organization-specific resources are validated on the backend to prevent one organization from accessing another organization's data.

---

## Error Handling and Validation

The backend uses centralized exception handling through a global exception handler.

Common HTTP response codes include:

| Status Code | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 400 | Invalid request or validation failure |
| 401 | Authentication required or invalid credentials |
| 403 | Access forbidden |
| 404 | Resource not found |
| 409 | Resource conflict or duplicate data |
| 500 | Internal server error |

Validation is applied to registration requests, event dates, ticket quantities, form fields, and other input data.

---

## Testing

The application has been manually tested during development using Postman and the browser.

Tested functionality includes:

- Organization registration and login.
- JWT authentication.
- Event creation and management.
- Event publishing and unpublishing.
- Ticket category creation and management.
- Dynamic registration form creation.
- Optional and required form fields.
- Public event registration.
- Unique registration code generation.
- Registration confirmation emails.
- Registration cancellation.
- Cancellation email notifications.
- Ticket availability updates.
- Participant search and filtering.
- CSV participant export.
- Event statistics.
- Landing page customization.
- Responsive frontend layout.

### Run Backend Tests

From the backend directory:

```bash
./mvnw test
```

On Windows PowerShell:

```powershell
.\mvnw.cmd test
```

### Build Frontend

From the frontend directory:

```bash
npm run build
```

---

## Future Enhancements

Potential improvements for future versions include:

- Online payment gateway integration.
- QR-code-based event tickets.
- Ticket PDF generation.
- QR-code check-in and attendance tracking.
- Speaker and sponsor management interfaces.
- Advanced analytics and reports.
- Event reminders and scheduled email notifications.
- Admin panel for platform-wide management.
- Docker-based deployment.
- Cloud hosting and production deployment.
- Automated unit and integration testing.

---

## Author

**Rajasaheb Biswal**

B.Tech in Mechanical Engineering | Aspiring Java Backend Developer

### GitHub

[https://github.com/rajasahebbiswal276-cyber](https://github.com/rajasahebbiswal276-cyber)

### Project Repository

[Event Management & Registration Platform](https://github.com/rajasahebbiswal276-cyber/event-management-platform)

---

## License

This project was developed as a software development assignment and learning project.

