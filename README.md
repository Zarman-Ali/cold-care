# Cold Care Healthcare System

Cold Care is a containerized healthcare appointment management system built with Spring Boot, MongoDB, Apache Kafka, and Docker. The application provides REST APIs for managing doctors and patient appointments while using event streaming for audit logging and system monitoring.

The system demonstrates a modern microservice style architecture combining REST APIs, event driven messaging, and containerized infrastructure.

---

# Running the Application

## Requirements

- Docker
- Docker Compose

## Start the System

Clone the repository and run:

```
docker-compose up --build
```

### This will start

- Zookeeper
- Kafka
- MongoDB
- Backend service
- Frontend service

---

# Accessing the Application

### Frontend

```
http://localhost
```

### Admin Panel

```
http://localhost/#admin
```

### Backend API

```
http://localhost:8080
```

### MongoDB

```
localhost:27017
```

### Kafka

```
localhost:29092
```

---

# Architecture

The application consists of the following components:

## Frontend
- Lightweight static web interface
- Served through Docker
- Communicates with backend APIs

## Backend
- Spring Boot REST API service
- Manages doctors and appointments
- Publishes and consumes Kafka events

## Database
- MongoDB used for persistent storage
- Stores doctors, appointments, and audit logs

## Event Streaming
- Apache Kafka used for event driven logging
- Every major action produces an event

## Container Infrastructure
- Entire stack runs using Docker Compose

---

# Features

- Doctor management system
- Appointment scheduling and updates
- Event driven audit logging
- Kafka based messaging
- MongoDB persistence
- Docker based deployment
- Admin panel for system management
- REST API architecture

---

# System Components

## Backend

The backend is implemented using Spring Boot and includes the following modules.

### Controllers

- **AppointmentController**
  - Create appointments
  - Update appointments
  - Delete appointments
  - Update appointment status

- **DoctorController**
  - Create doctors
  - Retrieve doctor information

- **DashboardController**
  - Provides aggregated system information

- **SystemController**
  - System level endpoints

### Services

- **KafkaMessagingService**
  - Publishes events to Kafka
  - Consumes Kafka events
  - Stores audit logs

- **DataPreloader**
  - Inserts sample data at application startup

### Repositories

Spring Data MongoDB repositories:

- AppointmentRepository
- DoctorRepository
- AuditLogRepository

### Models

- Appointment
- Doctor
- AuditLog

---

# Messaging System

Kafka is used to implement event driven logging.

### Events Generated

- Appointment creation
- Appointment modification
- Appointment status change
- Appointment deletion
- Doctor or staff addition

### Kafka Topic

```
appointment-events
```

All events are published to this topic and consumed by the backend to generate audit logs.

---

# Database

MongoDB is used as the primary database.

### Database Name

```
healthcare_titan
```

### Collections

- appointments
- doctors
- auditlogs

---

# Infrastructure

The application uses Docker Compose to run the entire stack.

### Services

- Zookeeper
- Kafka
- MongoDB
- Spring Boot Backend
- Frontend

---

# Project Structure

```
cold_care
│
├── backend
│   ├── src/main/java/com/healthcare
│   │   ├── controller
│   │   ├── model
│   │   ├── repository
│   │   ├── service
│   │   └── config
│   │
│   ├── src/main/resources
│   │   └── application.yml
│   │
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend
│   ├── index.html
│   └── Dockerfile
│
└── docker-compose.yml
```

---

# Technologies Used

## Backend
- Java 17
- Spring Boot
- Spring Web
- Spring Data MongoDB
- Spring Kafka

## Infrastructure
- Docker
- Docker Compose
- Apache Kafka
- Zookeeper
- MongoDB

## Frontend
- Static HTML interface

---

# Example API Endpoints

### Doctor APIs

- Get all doctors

```
GET /api/doctors
```

- Create doctor

```
POST /api/doctors
```

---

### Appointment APIs

- Get all appointments

```
GET /api/appointments
```

- Create appointment

```
POST /api/appointments
```

- Update appointment

```
PUT /api/appointments/{id}
```

- Update appointment status

```
PATCH /api/appointments/{id}/status
```

- Delete appointment

```
DELETE /api/appointments/{id}
```

---

# Event Logging

Every significant system action generates a Kafka event.

### Examples

- Appointment created
- Appointment updated
- Appointment status changed
- Appointment deleted
- Doctor added

These events are consumed by the backend and stored as audit logs in MongoDB.

This provides a simple event driven audit trail of system activity.

---

# Future Improvements

- Authentication and authorization
- Improved frontend UI
- Notification system for appointment reminders
- Analytics dashboard
- Microservice based scaling
- Role based access control

---

# License

This project is provided for educational and demonstration purposes.
