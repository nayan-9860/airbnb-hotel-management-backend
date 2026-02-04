 # 🏨 Airbnb Hotel Management & Booking System (Backend)

A **backend-focused Airbnb-like Hotel Management and Booking System** built using **Spring Boot**, designed to manage hotels, rooms, inventory, bookings, guests, and payments with a clean, scalable, and production-ready architecture.

This project focuses on **real-world backend design**, secure APIs, and proper domain modeling.

---

## 🚀 Tech Stack

- **Java 21+**
- **Spring Boot**
- **Spring Data JPA (Hibernate)**
- **Spring Security**
- **JWT Authentication**
- **PostgreSQL**
- **Maven**
- **RESTful APIs**

---

## ✨ Features

### 👤 User Management
- User registration and login
- JWT-based authentication
- Role-based authorization:
  - Guest
  - Hotel Manager
- Secure password encryption

---

### 🏨 Hotel & Room Management
- Create and manage hotels
- Add and manage rooms
- Room pricing and amenities
- Inventory and availability management
- Dynamic pricing strategies (surge, occupancy, holiday, urgency)

---

### 📅 Booking System
- Search hotels by city and availability
- Book rooms using check-in/check-out dates
- Booking lifecycle management:
  - RESERVED
  - GUESTS_ADDED
  - PAYMENTS_PENDING
  - CONFIRMED
  - CANCELLED
  - EXPIRED

---

### 👥 Guest Management
- Add multiple guests per booking
- Secure guest data handling
- Guest–booking relationship mapping

---

### 💳 Payment Handling
- Payment creation and tracking
- Payment status management
- Transaction ID validation
- Booking–payment linkage

---

## 🗄️ Database Design

- Well-normalized relational schema
- Core entities:
  - User
  - Hotel
  - Room
  - Inventory
  - Booking
  - Guest
  - Payment
- PostgreSQL with Hibernate auto-DDL support

---

## ⚙️ Project Setup

### ✅ Prerequisites
- Java 21 or later
- Maven
- PostgreSQL
- Git

---

### 🔧 Database Configuration

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/AirBnb_project
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

 ```

## ▶️ Run the Project
```
mvn clean install
mvn spring-boot:run

```

Application will start at:
```
http://localhost:8080

```
## 🧪 Testing
Context load test included
Build verified using:
mvn clean install

## 🔐 Authentication & Security
JWT-based authentication
Spring Security for API protection
Role-based access control
Secured endpoints using filters and authentication providers

## 🧪 API Testing (Postman)
Register a new user
Login to obtain JWT token
Pass token in request headers:
Authorization: Bearer <JWT_TOKEN>
Access secured APIs (hotels, rooms, bookings, payments)

## 📂 Project Structure
src/main/java/com/coding/airBnbApp
 ├── Controller
 ├── Service
 ├── Repository
 ├── Entity
 ├── Dto
 ├── Security
 ├── Strategy
 ├── Advice
 └── Exception

## 📡 API Structure

> API versioning is implemented using `/api/v1` to ensure backward
> compatibility and safe future enhancements.
 
Base URL:
http://localhost:8080/api/v1

##🔐 Authentication APIs
Base Path: /auth

Method	  Endpoint	              Description
POST	    /api/v1/auth/signup	    Register a new user
POST	    /api/v1/auth/login	    Authenticate user and return JWT access token
POST	    /api/v1/auth/refresh	  Generate new access token using refresh token (HttpOnly cookie)

### 🔒 Security Notes
- All secured APIs require JWT token
- Token must be passed in header:
  Authorization: Bearer <ACCESS_TOKEN>

 ## 📅 Booking APIs
 
Base Path: /bookings

Method	   Endpoint	                                Description
POST	   /api/v1/bookings/	                          Initialize a hotel booking
POST	   /api/v1/bookings/{bookingId}/addGuests	    Add guests to an existing booking

##🏨 Hotel Browse APIs (Public)

Base Path: /hotels

Method	   Endpoint	                   Description
GET	  /api/v1/hotels/search	           Search hotels by location, dates, and availability
GET	  /api/v1/hotels/{hotelId}/info	   Get detailed hotel information

## 🏨 Hotel Management APIs (Admin)

Base Path: /admin/hotels

Method	   Endpoint	                               Description
POST	   /api/v1/admin/hotels	                     Create a new hotel
GET	     /api/v1/admin/hotels/{hotelId}	           Get hotel details by ID
PUT	     /api/v1/admin/hotels/{hotelId}	           Update hotel details
DELETE	 /api/v1/admin/hotels/{hotelId}	           Delete hotel
PATCH	   /api/v1/admin/hotels/{hotelId}/activate	 Activate hotel

## 🛏️ Room Management APIs (Admin)

Base Path: /admin/hotels/{hotelId}/rooms

Method	      Endpoint	                                    Description
POST	  /api/v1/admin/hotels/{hotelId}/rooms	              Create a new room
GET	    /api/v1/admin/hotels/{hotelId}/rooms	              Get all rooms in a hotel
GET	    /api/v1/admin/hotels/{hotelId}/rooms/{roomId}  	    Get room by ID
DELETE	/api/v1/admin/hotels/{hotelId}/rooms/{roomId}	      Delete room


## 🔐 Authorization Overview

Role	       Access
Public	   Hotel search & hotel info
USER	     Booking & guest management
ADMIN	     Hotel & room management

JWT authentication

Refresh token via HttpOnly cookie
Role-based access control using Spring Security

## 📘 HTTP Status Codes Used
- 200 OK – Successful read/update
- 201 CREATED – Resource creation
- 204 NO CONTENT – Successful delete/activate
- 401 UNAUTHORIZED – Invalid or missing JWT
- 403 FORBIDDEN – Role-based access denied

## 🔄 Booking Flow (High-Level)

1. User searches hotels by city and dates
2. User initializes booking → status `RESERVED`
3. Guests are added → status `GUESTS_ADDED`
4. Payment initiated → status `PAYMENTS_PENDING`
5. Successful payment → status `CONFIRMED`
6. Booking can be cancelled or expires automatically

## 🛡️ Security Design Decisions

- Stateless authentication using JWT
- Refresh token stored in HttpOnly cookie to prevent XSS
- Access token passed via Authorization header
- Role-based endpoint protection using Spring Security filters

## 🚨 Global Exception Handling

- Centralized exception handling using `@ControllerAdvice`
- Custom domain exceptions for booking, payment, and inventory
- Meaningful HTTP responses with proper status codes
### Sample: Create Booking

POST /api/v1/bookings

Request Body:
```json
{
  "hotelId": 1,
  "roomId": 3,
  "checkIn": "2026-02-10",
  "checkOut": "2026-02-12"
}
```

## 📌 Notes for Recruiters
Backend-focused project (no frontend)
Real-world domain modeling
Clean layered architecture
Production-grade exception handling
Strategy pattern used for pricing logic
Easily extensible for microservices or frontend integration

## 🔮 Future Enhancements
Admin management APIs
Swagger / OpenAPI documentation
Docker containerization
CI/CD pipeline integration
Cloud deployment (AWS / GCP)

## 👨‍💻 Author
Nayan Joshi
Java | Spring Boot Backend Developer
GitHub: https://github.com/nayan-9860
Cloud deployment (AWS / GCP)
