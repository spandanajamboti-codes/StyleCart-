# StyleCart E-Commerce Platform

Welcome to StyleCart, a complete, full-stack web application designed for men's and women's fashion.

## Project Structure

- `backend/` - Spring Boot (Java) REST API
- `frontend/` - Pure HTML, CSS, and Vanilla JS UI
- `database/` - MySQL schema and sample data scripts

## Prerequisites

To run this application locally, ensure you have the following installed:
1. **Java Development Kit (JDK) 17+**
2. **MySQL Server** (Running on port 3306)
3. Any modern web browser

## Setup Instructions

### 1. Database Setup
1. Open your MySQL client (e.g., MySQL Workbench or Command Line).
2. Log in with your `root` credentials (the default configuration expects `root` / `root`). If your credentials differ, update the `application.properties` file in `backend/src/main/resources/`.
3. Run the script `database/schema.sql` to create the `stylecart` database and tables.
4. Run the script `database/data.sql` to populate sample products and the default Admin user.

*Default Admin Credentials:*
- **Email:** `admin@stylecart.com`
- **Password:** `admin`

### 2. Backend Setup
1. Open a terminal and navigate to the `backend` directory.
2. Build and run the Spring Boot application using the Gradle Wrapper:
   - **Windows:** `.\gradlew.bat bootRun`
   - **Mac/Linux:** `./gradlew bootRun`
3. The backend API will start at `http://localhost:8080`.

### 3. Frontend Setup
1. The frontend consists of pure, static HTML/CSS/JS files, meaning it doesn't require a build process (like Webpack or Vite).
2. Simply open `frontend/index.html` in your web browser, or use an extension like **Live Server** in VS Code for a better experience.
3. The frontend is configured to communicate with the backend at `http://localhost:8080/api`.

## Features Implemented
- **Pure CSS UI:** Modern, responsive design with hover effects, micro-animations, and dynamic layout.
- **Spring Security (JWT):** Secure user authentication and stateless sessions.
- **RESTful Architecture:** Clean API design with separate Controllers, Services, and Repositories.
- **Product Filtering:** Filter items by category (Men/Women) dynamically from the database.
- **Cart & Checkout:** Add items to cart, view total amount, and simulate checkout processing.
- **Admin Dashboard:** Specific endpoints for adding products accessible only by users with the `ROLE_ADMIN` role.
