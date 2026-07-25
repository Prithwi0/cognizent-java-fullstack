# My Full-Stack Java Journey (Weeks 1-6)

It's been a busy few weeks, but I've finally wrapped up the first 6 weeks of my Cognizant full-stack Java training. I wanted to put together a quick summary of what I've been working on, the concepts I learned, and how I approached everything.

## Week 1: Getting Back to Basics
I started off with core Java concepts, focusing heavily on **Data Structures and Algorithms** and **Design Patterns**. 
- I built a few small projects like an Inventory Management System, an E-commerce search function, and a Financial Forecasting tool. 
- The design patterns exercises were super helpful. Implementing the Singleton, Builder, and Adapter patterns from scratch made me realize how important good architecture is for writing clean code instead of just hacking things together.

## Week 2: Spring Framework & Databases
This is where things got really interesting. I jumped into the **Spring Framework**, starting with Spring Core and Maven. 
- I practiced Dependency Injection (both constructor and setter injection) and finally wrapped my head around Inversion of Control (IoC). 
- I also touched on Spring AOP for things like logging, which saves a lot of repetitive code.
- We then moved into **Spring Boot** and **Spring Data JPA/Hibernate**. I did several hands-on labs (like the `orm-learn` project) where I learned how to map Java objects to relational database tables, run custom JPQL queries, and built the backend for an Employee Management System. 

## Week 3: Building REST APIs and Security
I spent this week learning how to expose all that database logic via RESTful web services. 
- I built controllers for things like Countries and Employees, and learned how to handle errors cleanly using Global Exception Handlers.
- The biggest challenge here was definitely **Spring Security**. I learned how to secure my endpoints and implemented JWT (JSON Web Tokens) for authentication and authorization. It took some trial and error with the filters, but getting the token validation working felt like a huge win.

## Week 4: Microservices Architecture
This week completely changed how I look at backend architecture. Instead of a massive monolith, I learned how to break applications down into smaller, independent **Microservices**.
- I built individual microservices for an Account service and a Loan service.
- To make them talk to each other without hardcoding URLs, I set up a **Eureka Discovery Server** so they could register themselves dynamically.
- I used an **API Gateway** to route external requests to the right internal services, and used Feign clients to handle the communication between different microservices (like a composite service fetching data from both Account and Loan services at the same time).

## Weeks 5 & 6: Shifting to the Frontend with React
After four weeks of pure Java backend, I switched gears to frontend development with **ReactJS**.
- **Week 5** was mostly getting comfortable with React fundamentals: setting up basic projects, understanding the component lifecycle, and working with props and state.
- **Week 6** involved a lot of Hands-On Labs (HOLs) where I built out more complex React applications, managed state across multiple components, and learned how to structure a modern frontend project properly.

### How I Worked
I've been doing all this locally on my machine using standard tools—IntelliJ and VS Code for writing code, Maven for dependency management, and MySQL for the database layer. Every week, I break the exercises down, write the code locally, debug whatever breaks, and push my progress to GitHub. 

Looking back, the progression has made a lot of sense. I started with pure Java logic, moved to database management and REST APIs, scaled that up to microservices, and finally learned how to build a frontend to consume it all. Ready for Week 7!
