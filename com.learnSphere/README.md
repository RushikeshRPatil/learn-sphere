# Learn Sphere

Learn Sphere is a Java Full Stack online learning platform built with Spring Boot, Thymeleaf, JPA, MySQL, and Razorpay integration.

## Tech Stack
- Java 17+
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Thymeleaf
- MySQL
- Razorpay Java SDK

## Frontend Theme
This project uses the following color palette:
- `#8A7650`
- `#8E977D`
- `#ECE7D1`
- `#DBCEA5`

## Prerequisites
- Java installed (`java -version`)
- MySQL running on `localhost:3306`
- Database created: `ls3`
- Maven Wrapper available in project (`mvnw.cmd`)

## Configuration
Update DB credentials in `src/main/resources/application.properties` if needed:
- `spring.datasource.url`
- `spring.datasource.username`
- `spring.datasource.password`

Default port:
- `server.port=9996`

## Run the Project
From `com.learnSphere` directory:

```powershell
$root='D:\My Studies\KodNest\Learn sphere ( Java Full Stack )\learn-sphere\com.learnSphere'
java "-Dmaven.multiModuleProjectDirectory=$root" -classpath "$root\.mvn\wrapper\maven-wrapper.jar" org.apache.maven.wrapper.MavenWrapperMain spring-boot:run
```

Open in browser:
- `http://localhost:9996/`

## Features
- User registration/login (Student/Trainer)
- Trainer: add courses and lessons
- Student: purchase and view courses
- Lesson comments
- Razorpay order creation and payment signature verification endpoint
