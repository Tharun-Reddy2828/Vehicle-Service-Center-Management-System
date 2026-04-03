# Vehicle Service Center Management System

A full-stack web application designed for vehicle service centers to manage customers, appointments, job cards, inventory, billing, and feedback.

## Features

- **Role-based Authentication**: Secure access for Admins, Staff, and Customers using JWT.
- **Dashboard**: Track revenue, popular services, low stock, and view real-time statistics.
- **Appointment Booking**: Integrated scheduling system mapped to customers and vehicles.
- **Service Records (Job Cards)**: Detailed breakdown of labor cost, parts used, mechanic assigned, and status.
- **Inventory Management**: Track spare parts stock, category, supplier, and receive low-stock alerts.
- **Billing & Invoices**: Auto-generate invoices from completed service records. Monitor payment status (Pending, Partial, Paid).
- **Feedback**: Collect post-service ratings and comments.

## Tech Stack

- **Backend**: Spring Boot 3 (Java 17), Spring Data JPA, Spring Security (JWT)
- **Database**: H2 in-memory (swappable to MySQL via `application.properties`)
- **Frontend**: React (Vite), Material-UI (MUI), Recharts, Axios
- **API Documentation**: Swagger / SpringDoc OpenAPI

## Setup & Running Locally

### Prerequisites

- Java 17+ and Maven
- Node.js 18+

### Running the Backend

The backend uses an H2 in-memory database with pre-populated seed data. There is no external database setup required for testing.

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```
2. Start the Spring Boot application:
   ```bash
   mvn spring-boot:run
   ```
3. The API will be available at `http://localhost:8080`
4. Access the **Swagger API Docs** at `http://localhost:8080/swagger-ui.html`
5. Access the **H2 Database Console** at `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:mem:servicecenterdb`
   - Username: `sa`
   - Password: *(leave blank)*

### Running the Frontend

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install dependencies:
   ```bash
   npm install
   ```
3. Start the Vite development server:
   ```bash
   npm run dev
   ```
4. Access the web interface at `http://localhost:5173`

## Seed Data Accounts

The application includes sample data to get you started immediately. Use any of the following accounts (password is `password123` for all):

| Role | Username | Password |
|------|----------|----------|
| Admin | admin | password123 |
| Staff | staff1 | password123 |
| Config | staff2 | password123 |
| Customer | customer1 | password123 |
| Customer | customer2 | password123 |
