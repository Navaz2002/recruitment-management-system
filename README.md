# Recruitment Management System

## Project Description
This project is a **Recruitment Management System** that allows users to register, upload resumes, browse and apply for jobs, while admins can manage job postings and applicants. The platform is designed to streamline recruitment and application tracking.

---

## Entities
- **User**: Represents platform users.
- **Profile**: Stores user-specific data, including resume information.
- **Job**: Represents job postings created by admins.
- **Admin**: Represents administrative users who can manage jobs and applicants.

## Functionalities

### Users
- Register a new account.
- Upload resumes.  
- Get all job listings
- Apply for a job by its ID.

### Authentication
- User login to obtain access tokens.
- Refresh access tokens.

### Admins
- Create new job postings.
- Fetch details of a specific job along with its applicants.
- Retrieve information of a specific applicant.

---

---

## Tech Stack
- **Backend:** Java 17, Spring Boot
- **Architecture:** Spring MVC (Model-View-Controller)
- **Data Access:** Spring Data JPA, Hibernate
- **Security:** Spring Security with JWT authentication
- **Database:** MySQL
- **Build Tool:** Maven
- **APIs:** RESTful endpoints for users, merchants (CRUD), and planned admin features

---

## Implementation
The backend follows a **Spring Boot MVC architecture** with layered design for maintainability and scalability. Key components:

- **Controllers:** Handle HTTP requests and map endpoints for users, admins, jobs.
- **Services:** Contain business logic, such as user signups, fetching jobs, applying for jobs etc.
- **Repositories:** Use Spring Data JPA to interact with the database for CRUD operations.
- **Entities:** Represent database tables for users, jobs, profiles, etc.
- **Security:** Spring Security with JWT handles authentication and authorization for users.


## Environment Variables

- This project uses a `.env` file to store sensitive environment-specific settings such as database credentials, JWT secrets, and API_LAYER_KEYs.

- A template file `.env.example` is included in the repository to show the required variables.  



## Setup & Run Instructions

Step 1: Clone the repository from GitHub.  
Step 2: Navigate to the project directory.  
Step 3: Configure environment variables by copying `.env.example` to `.env` and filling in your own values for database credentials, JWT secret, and Api_Layer key.  
Step 4: Build the project using Maven with the command `mvn clean install`.  
Step 5: Run the application with the command `mvn spring-boot:run`.


### Postman Collection

This repository includes a **Postman collection** to help you test all API endpoints easily.

#### How to Use
1. Open **Postman** on your system.
2. Go to **File → Import** and select name of the included postman collection.
3. Set the environment variable `{{baseUrl}}` to your API URL.
4. Send requests directly from the collection to test authentication, product, and merchant APIs.


