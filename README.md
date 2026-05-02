# ILCarro Web API Test Automation Project
A lightweight Java‑based API automation project for testing ILCarro Web REST API.  
Designed as a clean and simple framework suitable for learning, practice, and junior‑level portfolio projects.

## Overview
This project contains automated tests for ILCarro Web API using:

**Java 17**

**RestAssured**

**TestNG**

**Gradle**

The goal is to practice API testing, work with HTTP requests, and validate ILCarro functionality such as user authentication and car management.

---

## Objectives
- Learn and practice REST API automation
- Implement basic CRUD operations
- Build a simple and clean test structure
- Work with authentication (login + token)
- Validate responses and status codes

---

## Project Structure
```
QA_50_32_IlCarro_Web_Api
│
├── src
│   └── test
│       └── java
│           ├── tests        # Test classes
│           ├── dto          # Request/response models
│           └── utils        # Helpers (config, endpoints)
│
├── build.gradle
└── README.md
```
## Authentication
ILCarro API requires:
- User email
- Password
- Token (returned after login)

Credentials are stored in configuration files or environment variables depending on your setup.

## Example Test
```java
@Test
public void loginPositiveTest() {
    LoginRequestDto request = new LoginRequestDto("user@example.com", "Password123!");
    LoginResponseDto response = AuthApi.login(request);

    Assert.assertEquals(response.getStatus(), 200);
    Assert.assertNotNull(response.getToken());
}
```
## How to Run Tests
1. Install dependencies Java 17, Gradle, Internet connection
2. Run tests
```
./gradle clean test
```
## Implemented Features
-- Login positive test
-- Login negative test
-- Basic response validation
-- DTO‑based request/response models
-- Simple reusable API methods

## Roadmap
-- Add tests for car creation
-- Add tests for car deletion
-- Add negative tests
-- Add Allure reporting
-- Add CI/CD (GitHub Actions)

## Author
Ilya Lapidus
QA Automation Engineer
GitHub: https://github.com/IlyaQaTes