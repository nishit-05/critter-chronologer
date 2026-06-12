# Critter Chronologer

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7-brightgreen)
![Maven](https://img.shields.io/badge/Build-Maven-blue)
![MySQL](https://img.shields.io/badge/Database-MySQL-4479A1)
![H2](https://img.shields.io/badge/Tests-H2-lightgrey)
![License](https://img.shields.io/badge/License-MIT-yellow)

A scheduling service for a small business that takes care of animals. The business has customers
who own pets, employees who provide services, and a calendar of events that brings the two
together. This Spring Boot application lets you create customers and their pets, register
employees and the skills they have, set when each employee is available, and then book schedules
that say which employees are doing which activities with which pets on a given day.

It is built as a REST API. You send and receive JSON, and the data is saved in a MySQL database.

## Features

- Create customers (pet owners) and look them up.
- Add pets of any type to a customer, from cats and dogs to lizards and birds.
- Register employees along with the skills they hold.
- Set and change the days of the week an employee is available to work.
- Find which employees have the right skills and are free on a particular day.
- Book a schedule that links one or more employees and pets to a set of activities on a date.
- Look up the schedules tied to an employee, a pet, or a customer.

## How It Works

The application is split into clear layers so each part has one job.

Requests arrive at the **controller** layer. The controllers speak in DTOs, which are the plain
JSON shapes the front end cares about. A controller's only real work is translating a DTO into an
entity on the way in and back into a DTO on the way out, then calling a service.

The **service** layer holds the business logic and owns the transactions. It is where the rules
live. For example, when you ask which employees are available for a job, the service first asks the
data layer for everyone working that day, then filters that list down to the employees who hold
every skill the job needs. Validation, such as refusing to schedule a pet that does not exist, also
happens here.

The **data** layer is a set of Spring Data repositories, one per entity. Each repository returns
its own kind of entity and nothing else. Looking up pets by owner lives in the pet repository,
looking up schedules by employee lives in the schedule repository, and so on. A single query can
join across tables to answer a question, but it never tries to do two unrelated jobs at once.

For the data model, customers and employees are kept as two separate entities rather than sharing a
parent class. They have very little in common, so two simple tables are easier to read and query
than one inheritance hierarchy. Pets are all stored in a single table with the animal type held as
an enum, which means adding a new kind of pet is just a new enum value, not a new table. A schedule
links to its employees and pets through many to many relationships, because one event can involve
several of each and any employee or pet can take part in many events over time.

## Built With

- Java 17
- [Spring Boot](https://spring.io/projects/spring-boot) (web and data JPA starters)
- [Hibernate](https://hibernate.org/) as the JPA provider
- Maven (build tool and dependency management)
- [MySQL](https://www.mysql.com/) as the external database
- [H2](https://www.h2database.com/) as the in memory database for tests
- [JUnit 5](https://junit.org/junit5/) and [Guava](https://github.com/google/guava) for the tests

## Requirements

- Java JDK 17
- Maven 3.6.3 or higher
- A running MySQL server (only needed to run the application, not to run the tests)

## Getting Started

Clone the repository and move into the project folder:

```
git clone https://github.com/nishit-05/critter-chronologer.git
cd critter-chronologer
```

### Set up the database

Create a database for the application, or let it create one for you. The connection settings live in
`src/main/resources/application.properties`. Update the database name, username, and password to
match your local MySQL setup:

```
spring.datasource.url=jdbc:mysql://localhost:3306/critter?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true&createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=password
```

Hibernate builds and updates the tables for you on start up, so you do not have to write any SQL by
hand.

### Run the tests

```
mvn test
```

The tests use an in memory H2 database, configured in `src/test/resources/application.properties`,
so they run without MySQL. You should see all of the tests pass with a `BUILD SUCCESS` message at
the end.

### Run the application

```
mvn spring-boot:run
```

The service starts on port 8082. You can also build a jar and run that:

```
mvn package
java -jar target/critter-chronologer-1.0.jar
```

## Trying It Out

A Postman collection is included at `src/main/resources/Udacity.postman_collection.json`. Import it
into Postman to get ready made requests for every endpoint. A good order to follow is:

1. Create a customer.
2. Create a pet for that customer.
3. Create an employee.
4. Set the employee's availability.
5. Check which employees are available for a service on a date.
6. Create a schedule.
7. Look up schedules by employee, pet, or customer.

## API Endpoints

### Users

- `POST /user/customer` - create a customer.
- `GET /user/customer` - list all customers.
- `GET /user/customer/pet/{petId}` - find the owner of a pet.
- `POST /user/employee` - create an employee.
- `POST /user/employee/{employeeId}` - get an employee by id.
- `PUT /user/employee/{employeeId}` - set the days an employee is available.
- `GET /user/employee/availability` - find employees with the right skills who are free on a date.

### Pets

- `POST /pet` - create a pet and link it to its owner.
- `GET /pet/{petId}` - get a pet by id.
- `GET /pet` - list all pets.
- `GET /pet/owner/{ownerId}` - list the pets that belong to a customer.

### Schedules

- `POST /schedule` - create a schedule.
- `GET /schedule` - list all schedules.
- `GET /schedule/pet/{petId}` - list schedules that include a pet.
- `GET /schedule/employee/{employeeId}` - list schedules that include an employee.
- `GET /schedule/customer/{customerId}` - list schedules that include a customer's pets.

## Project Structure

- `entity/` - the JPA entities (Customer, Employee, Pet, Schedule) that map to database tables.
- `data/` - the Spring Data repositories, one per entity, that isolate database access.
- `service/` - the business logic and transaction boundaries.
- `user/`, `pet/`, `schedule/` - the controllers, DTOs, and enums grouped by area.
- `CritterApplication.java` - the entry point that starts Spring Boot.

## Author

**Nishit Dongre**

- GitHub: [@nishit-05](https://github.com/nishit-05)

## Contact

If you have any questions or feedback, feel free to reach out:

- LinkedIn: [Nishit Dongre](https://www.linkedin.com/in/nishitdongre/)
- Email: nishitdongre@gmail.com

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
