# Java Learning and CampusERP

This repository brings together Java learning exercises, Spring notes, and a
CampusERP web application.

## Repository contents

### Java exercises — [`HCLTECH/`](./HCLTECH/)

The main Java learning collection is organized into day-based folders, with
additional exercises in `Exams/`. Topics include:

- Java basics, variables, data types, and type casting
- Classes, objects, constructors, and inheritance
- Access modifiers, interfaces, and polymorphism
- Exceptions, collections, and generics
- Lambdas, streams, and `Optional`
- Date and time APIs, concurrency, records, and sealed classes


### Spring notes — [`HCLTECH/Notes/`](./HCLTECH/Notes/)

[`spring.txt`](./HCLTECH/Notes/spring.txt) contains study notes on Spring and
Spring Boot concepts, including beans, configuration, application lifecycles,
REST APIs, and security.

### CampusERP — [`CampusConnect/CampusERP_TEAM7/`](./CampusConnect/CampusERP_TEAM7/)

CampusERP is a role-based web application concept for academic operations and
student placement workflows. Its project is organized into:

- `backend/` — Java 17 and Spring Boot 3.3.5 REST API. The current backend
  includes authentication and placement modules, plus shared API response and
  exception-handling components.
- `frontend/` — React 18 application built with Vite, React Router, Axios, and
  Tailwind CSS.
- `docs/api-contract.md` — API contract covering the planned API routes,
  response format, and user roles.

The existing student-management exercise is in
[`HCLTECH/Exams/day08Project/b70_student_system.java`](./HCLTECH/Exams/day08Project/b70_student_system.java).
It is a console-based CRUD program using object-oriented design and a
`LinkedHashMap`; regular and scholarship students have different grading
criteria.

#### Run the backend

Requirements: JDK 17 and Maven.

```sh
cd CampusConnect/CampusERP_TEAM7/backend
mvn spring-boot:run
```

Run backend tests with:

```sh
mvn test
```

#### Run the frontend

Requirements: Node.js and npm.

```sh
cd CampusConnect/CampusERP_TEAM7/frontend
npm install
npm run dev
```

Build the frontend with `npm run build`.


