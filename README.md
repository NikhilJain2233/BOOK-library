Book Library Application

A full-stack Book Library web application built using Spring Boot, MySQL, HTML, CSS, and JavaScript.
This project allows users to search books using the Google Books API, authenticate users, and save favorite books.

Features
User Signup
User Login Authentication
Search Books using Google Books API
Dynamic Book Rendering
Save Favorite Books
Fetch User Favorites
Responsive UI
MySQL Database Integration
REST API Architecture
Tech Stack
Frontend
HTML5
CSS3
JavaScript
Backend
Java Spring Boot
Spring MVC
Spring Data JPA
Hibernate
Database
MySQL
API
Google Books API
Project Architecture
Frontend
   ↓
REST API Calls
   ↓
Spring Boot Backend
   ↓
Service Layer
   ↓
Repository Layer
   ↓
MySQL Database
Folder Structure
src/main/java
│
├── config
│   ├── JwtFilter
│   ├── JwtUtil
│   └── SecurityConfig
│
├── controller
│   ├── AuthController
│   ├── BookController
│   └── FavoriteController
│
├── model
│   ├── User
│   ├── Favorite
│   └── Review
│
├── repository
│   ├── AuthRepository
│   └── FavoriteRepository
│
├── service
│   ├── AuthService
│   └── FavoriteService
Database Tables
Users Table

Stores user authentication details.

CREATE TABLE users(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255),
    email VARCHAR(255),
    password VARCHAR(255)
);
Favorites Table

Stores user saved books.

CREATE TABLE favorites(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    book_id VARCHAR(255),
    title VARCHAR(255),
    author VARCHAR(255),
    image TEXT
);
Authentication System

The application uses:

Spring Security
JWT Authentication
BCrypt Password Encryption

Features:

Secure Login
Secure Signup
Password Encryption
Token-based Authentication
Google Books API

Used to:

Search books
Fetch book details
Display authors
Display covers
Open previews

Example API:

https://www.googleapis.com/books/v1/volumes?q=harry+potter
Favorite System

Users can:

Save books
Fetch favorite books
Store books in MySQL database

Flow:

Click ❤️
   ↓
Frontend API Request
   ↓
Spring Boot Controller
   ↓
Service Layer
   ↓
Repository Layer
   ↓
MySQL Database
API Endpoints
Authentication APIs
Signup
POST /auth/signup
Login
POST /auth/login
Book APIs
Search Books
GET /auth/books/search?q=bookname
Favorite APIs
Add Favorite
POST /favorites/add
Get User Favorites
GET /favorites/{userId}
How To Run Project
Backend
Open project in IntelliJ
Configure MySQL database
Add API key in application.properties
Run Application.java
Frontend

Open:

home.html

through Spring Boot static folder.

Future Improvements
Reviews & Ratings
Reading History
Admin Dashboard
Book Recommendations
AI Book Suggestions
User Profiles
Dark/Light Theme
Reading Progress Tracker
Author

Nikhil Jain

Full Stack Developer | UI/UX Designer | Java Backend Learner
