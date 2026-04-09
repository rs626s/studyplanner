# My Study Planner - Spring 2026

## Description

This is a Spring Boot web application to track assignments for Spring 2026. Users can add, view, update, and delete assignments. It uses MySQL as the database. The app runs using Docker and Docker Compose.

---

## Docker Setup

This project uses two containers:

* `studyplanner-app` for the Spring Boot application
* `mysql-db` for the MySQL database

Docker Compose is used so both services can be started with a single command.

A multi-stage Docker build is used to build the application using Maven and run it on Tomcat.

---

## Application Context Path

This application is deployed using ROOT.war on Apache Tomcat. Therefore, there is no custom context path. The application can be accessed directly at:
```bash
http://localhost:8080
```

All endpoints are relative to the root:

* http://localhost:8080/assignments
* http://localhost:8080/assignments/form

---

## How to Run the Application

### Step 1

Download the project zip file, extract it, and open a terminal in the project root directory.

### Step 2

Build and start the containers:

```bash
docker compose up --build
```

Step 3

Wait for containers to fully start (MySQL may take a few seconds).

Step 4

Open your browser and go to:
```bash
http://localhost:8080
```

Step 5

Use the application to add, view, edit, and delete assignments and the following URL to test database operations:
```bash
http://localhost:8080/assignments
```


From this page you can:

* View all assignments
* Add a new assignment
* Edit an assignment
* Delete an assignment

## Stopping the Application
```bash
docker compose down
```

## Database Configuration

The application connects to MySQL using environment variables defined in docker-compose.yml.

### Verify Database in MySQL Container

To verify the database and tables, follow the steps below:

#### Step 1: Access MySQL container
```bash
docker exec -it mysql-db mysql -u csc615user -p
```

Enter password:
```bash
csc615password
```
 

#### Step 2: Check database
```bash
SHOW DATABASES;
USE csc615planner;
SHOW TABLES;
```

You can see the assignment table created automatically by the application.

#### Data Persistence

A Docker volume is configured to persist MySQL data.
##### To test persistence:
* Add some assignments
* Run:
```bash
docker compose restart
```
* Verify data is still available
```bash
SELECT * FROM assignments;
```