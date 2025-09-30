##  Spring Core

Spring core is the foundation of the Spring framework.

#### Inversion of Control(IoC) : -

Instead of objects creating their dependencies themselves, Spring injects the dependencies. This makes the code loosely coupled. 

Example :- A Car class doesn't create Engine; Spring injects an Engine object into Car.

#### Beans :-

Beans are simply objects managed by Spring IoC container. You define them, and Spring takes care of their lifecycle.

#### Dependency Injection (DI) : -

A design pattern where dependencies are "injected" into a class rather than the class creating them.

###### Types of DI :-

Construction Injection

Setter Injection

Field Injection

## Spring Boot Basics :-

Spring Boot is a framework built on Spring to simplify development.

#### Auto-Configuration :-

Spring Boot can automatically configure your application based on the dependencies you have in the classpath. For Example, if you include spring-boot-starter-web , it sets up Tomcat and Spring MVC automatically.

#### Starter dependencies :-

Predefined Maven/ Gradle dependencies that bundle related libraries together.

Example :-

spring-boot-starter-web -> For building REST APIs

spring-boot-starter-data-jpa -> For database and JPA integration

spring-boot-starter-security -> For security

## Spring MVC (Model-View-Controller)

Spring MVC is a web framework within Spring.

#### Controllers :- 

Classes annotated with @COntroller or @RestController that handle HTTP requests.

#### REST endpoints :-

@GetMapping , @PostMapping, etc., expose APIs over HTTP.

Example:

@RestController
public class UserController {
    @GetMapping("/users")
    public List<User> getUsers() {
        return List.of(new User("Alice"), new User("Bob"));
    }
}

#### View vs REST :-

Traditional MVC returns HTML pages(View), whereas REST controllers return JSON or XML.

## Spring Data JPA & Hibernate :-

These are used for database interaction.

#### ORM (Object Relational Mapping) : -

Maps Java objects to database tables. Hibernate is a popular ORM tool.

#### JPQL (Java Persistence Query Language) :-

SQL-like queries that work with entities, not tables.

#### Criteria API :-

A type-safe way to build queries programmatically without writting JPQL.

## Spring security

Spring security adds authentication and authorization.

#### Authentication : 

Verifying identity (e.g., login with username & password)

#### Authorization :

Controlling access(e.g., only admins can delete a user.)

#### JWT(JSON web tokens ) :-

Used for stateless authentication; client sends token on each request.

#### OAuth2(basic flow) :-

Allows authentication via external providers like Google/Facebook. The flow :

1. User requests login via provider.

2. Provider authenticates and sends back a token.

3. Ypur app uses the token to get user info and grant access.

### Summary :

Spring boot is like a full toolkit for building modern Java applications, with Spring Core at the heart, MVC for web, Data JPA for DB, and Security for protecting your app.

