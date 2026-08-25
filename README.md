# 📒 Address Book Application

A Java-based web application for managing contacts and their addresses. The application provides CRUD operations for contacts and addresses using Spring MVC, Spring JDBC, and PostgreSQL.

The project follows a layered architecture to separate the web, business, data access, and database layers.

---

## 📌 Project Overview

The **Address Book Application** is designed to manage contact information and multiple addresses associated with each contact.

The application allows users to:

* Create contacts
* Retrieve contacts by ID
* View all contacts
* Update contact information
* Delete contacts
* Search contacts by name
* Create addresses for contacts
* Retrieve addresses by contact ID
* Update address information
* Delete addresses

The project demonstrates how a Java web application can interact with a relational database using **Spring JDBC and JdbcTemplate**.

---

## 🚀 Features

### Contact Management

* ➕ Add a new contact
* 🔍 Get a contact by ID
* 📋 Get all contacts
* ✏️ Update contact details
* 🗑️ Delete a contact
* 🔎 Search contacts by name

### Address Management

* ➕ Add an address
* 🔍 Get an address by ID
* 📋 Get all addresses associated with a contact
* ✏️ Update address details
* 🗑️ Delete an address

---

## 🛠️ Tech Stack

| Technology              | Purpose                                |
| ----------------------- | -------------------------------------- |
| **Java 21**             | Core programming language              |
| **Spring MVC 6.2**      | Web framework and request handling     |
| **Spring JDBC 6.2**     | Database access using JdbcTemplate     |
| **PostgreSQL**          | Relational database                    |
| **Maven**               | Build and dependency management        |
| **Jackson**             | JSON serialization and deserialization |
| **Jakarta Servlet API** | Servlet-based web application support  |
| **Tomcat**              | Application deployment                 |
| **WAR**                 | Application packaging                  |

---

## 🏗️ Architecture

The application follows a layered architecture:

```text
Client
   |
   | HTTP Request
   v
Controller Layer
   |
   v
Service Layer
   |
   v
DAO Layer
   |
   v
Database
   |
   v
HTTP Response
```

### Architecture Layers

#### Controller Layer

The controller layer handles incoming HTTP requests and sends responses to the client.

```text
ContactController
AddressController
```

#### Service Layer

The service layer contains the business logic and acts as an intermediate layer between the controller and DAO layers.

```text
ContactService
AddressService
```

#### DAO Layer

The DAO layer performs database operations using JDBC and Spring's JdbcTemplate.

```text
ContactDAO
AddressDAO
```

#### Model Layer

The model layer represents application data.

```text
Contact
Address
```

#### Utility Layer

The utility layer contains reusable database-related functionality.

```text
DBConnection
```

---

## 📂 Project Structure

```text
AddressBook/
│
├── .gitignore
├── pom.xml
├── README.md
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── bridgelabz/
│   │   │           │
│   │   │           ├── Main.java
│   │   │           │
│   │   │           ├── controller/
│   │   │           │   ├── ContactController.java
│   │   │           │   └── AddressController.java
│   │   │           │
│   │   │           ├── service/
│   │   │           │   ├── ContactService.java
│   │   │           │   └── AddressService.java
│   │   │           │
│   │   │           ├── dao/
│   │   │           │   ├── ContactDAO.java
│   │   │           │   └── AddressDAO.java
│   │   │           │
│   │   │           ├── model/
│   │   │           │   ├── Contact.java
│   │   │           │   └── Address.java
│   │   │           │
│   │   │           └── util/
│   │   │               └── DBConnection.java
│   │   │
│   │   ├── resources/
│   │   │
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           ├── dispatcher-servlet.xml
│   │           └── web.xml
│   │
│   └── test/
│       └── java/
│
└── target/
```

---

# ⚙️ Technologies and Concepts Used

## Java

The application is developed using Java and uses object-oriented programming concepts such as:

* Classes and Objects
* Encapsulation
* Constructors
* Methods
* Collections
* Exception Handling

---

## Spring MVC

Spring MVC is used to create REST endpoints and handle HTTP requests.

The application uses:

```text
@RestController
@RequestMapping
@GetMapping
@PostMapping
@PutMapping
@DeleteMapping
@PathVariable
@RequestParam
@RequestBody
```

---

## Spring JDBC

Spring JDBC is used to communicate with PostgreSQL.

The project uses:

```text
JdbcTemplate
DataSource
RowMapper
```

Spring JDBC simplifies database operations and reduces boilerplate JDBC code.

---

## PostgreSQL

PostgreSQL is used as the relational database for storing:

* Contact information
* Address information

The database maintains the relationship between contacts and addresses.

---

## Maven

Maven is used for:

* Dependency management
* Project building
* Compilation
* Packaging
* WAR generation

Important dependencies include:

```text
spring-webmvc
spring-jdbc
postgresql
jackson-databind
jakarta.servlet-api
```

---

## Jackson

Jackson is used to convert:

```text
Java Object
     ↕
JSON
```

Example request:

```json
{
  "name": "Navya"
}
```

Spring uses Jackson to convert JSON request data into Java objects and Java objects into JSON responses.

---

# 📖 REST API Endpoints

## Contact APIs

| Method | Endpoint                       | Description            |
| ------ | ------------------------------ | ---------------------- |
| POST   | `/contacts`                    | Add a new contact      |
| GET    | `/contacts/{id}`               | Get contact by ID      |
| GET    | `/contacts`                    | Get all contacts       |
| PUT    | `/contacts/{id}`               | Update contact         |
| DELETE | `/contacts/{id}`               | Delete contact         |
| GET    | `/contacts/search?name={name}` | Search contact by name |

---

## Address APIs

| Method | Endpoint                         | Description                 |
| ------ | -------------------------------- | --------------------------- |
| POST   | `/addresses`                     | Add a new address           |
| GET    | `/addresses/{id}`                | Get address by ID           |
| GET    | `/addresses/contact/{contactId}` | Get addresses by contact ID |
| PUT    | `/addresses/{id}`                | Update address              |
| DELETE | `/addresses/{id}`                | Delete address              |

---

# 🔌 API Examples

## Create Contact

```http
POST /contacts
```

Example request:

```json
{
  "name": "Navya",
  "email": "navya@example.com",
  "phoneNumber": "9876543210"
}
```

---

## Get Contact by ID

```http
GET /contacts/1
```

---

## Get All Contacts

```http
GET /contacts
```

---

## Update Contact

```http
PUT /contacts/1
```

Example request:

```json
{
  "name": "Navya",
  "email": "navya.updated@example.com",
  "phoneNumber": "9876543210"
}
```

---

## Delete Contact

```http
DELETE /contacts/1
```

---

## Search Contact by Name

```http
GET /contacts/search?name=Navya
```

---

## Create Address

```http
POST /addresses
```

Example request:

```json
{
  "contactId": 1,
  "addressLine": "Example Address",
  "city": "Bengaluru",
  "state": "Karnataka",
  "zipCode": "560001"
}
```

---

## Get Address by ID

```http
GET /addresses/1
```

---

## Get Addresses by Contact ID

```http
GET /addresses/contact/1
```

---

## Update Address

```http
PUT /addresses/1
```

---

## Delete Address

```http
DELETE /addresses/1
```

---

# 🔄 Application Flow

```text
                    Client
                      |
                      | HTTP Request
                      v
               DispatcherServlet
                      |
                      v
                 Controller
                      |
                      v
                   Service
                      |
                      v
                     DAO
                      |
                      v
                 JdbcTemplate
                      |
                      v
                  PostgreSQL
                      |
                      v
                 HTTP Response
```

---

# ⚙️ Configuration Files

## `pom.xml`

Contains Maven dependencies and project build configuration.

The project uses WAR packaging:

```xml
<packaging>war</packaging>
```

---

## `web.xml`

Configures the Spring MVC DispatcherServlet.

Location:

```text
src/main/webapp/WEB-INF/web.xml
```

---

## `dispatcher-servlet.xml`

Contains Spring MVC configuration.

Location:

```text
src/main/webapp/WEB-INF/dispatcher-servlet.xml
```

---

# 🗄️ Database

The application uses PostgreSQL as the database.

Before running the project, make sure PostgreSQL is installed and running.

Create the required database:

```sql
CREATE DATABASE address_book_db;
```

Update the database connection details according to your local PostgreSQL configuration.

---

# ▶️ Setup and Installation

## 1. Clone the Repository

```bash
git clone https://github.com/<your-username>/AddressBook.git
```

Navigate to the project directory:

```bash
cd AddressBook
```

---

## 2. Configure PostgreSQL

Create the required database and configure the database connection in the application.

Make sure the following details are correct:

```text
Database URL
Username
Password
Driver Class
```

---

## 3. Build the Project

```bash
mvn clean install
```

This command will:

* Download dependencies
* Compile the application
* Run tests
* Generate the build artifact

---

## 4. Package the Application

```bash
mvn clean package
```

This generates a WAR file.

---

## 5. Deploy the Application

Deploy the generated WAR file to a compatible Jakarta Servlet container such as Tomcat.

Start the server and access the application through the configured URL.

---

# 🧪 Testing

The project contains a test structure under:

```text
src/test/java
```

Run tests using:

```bash
mvn test
```

---

# 📌 Key Learning Concepts

This project demonstrates:

* Java Web Application Development
* Spring MVC
* REST APIs
* CRUD Operations
* Spring JDBC
* JdbcTemplate
* PostgreSQL Database Connectivity
* DAO Pattern
* Layered Architecture
* JSON Request and Response Handling
* Maven Dependency Management
* WAR Packaging
* Jakarta Servlet API
* HTTP Methods
* MVC Architecture
* Database Operations

---

# 🌿 Git Branch Strategy

The project can follow the following professional branch structure:

```text
main
│
├── feature/contact-module
├── feature/address-module
├── feature/database-config
├── feature/spring-configuration
├── feature/testing
└── docs/project-documentation
```

### `main`

Contains stable and working code.

### Feature Branches

Used to develop individual modules independently.

Example:

```text
feature/contact-module
feature/address-module
```

### Documentation Branch

Used for README and project documentation updates.

---

# 📝 Commit Convention

The project follows meaningful commit messages.

Examples:

```text
feat: add contact model
feat: implement contact CRUD operations
feat: add address management module
fix: handle invalid contact ID
docs: add project documentation
refactor: improve DAO structure
config: add Spring MVC configuration
```

---

# 🔮 Future Enhancements

The following features can be added in the future:

* Add DTO pattern
* Add Bean Validation
* Add Global Exception Handling
* Add Custom Exceptions
* Add Spring Data JPA
* Add Hibernate ORM
* Add Pagination
* Add Sorting
* Add Swagger / OpenAPI
* Add Spring Security
* Add JWT Authentication
* Add Logging
* Add Unit Testing
* Add Integration Testing
* Add Docker Support
* Convert the application to Spring Boot

---

# 👩‍💻 Author

**R Navya**

Java Full Stack Developer | Spring MVC | Spring JDBC | PostgreSQL

Developed as part of Java, Spring Framework, JDBC, and database learning.

---

## ⭐ Support

If you found this project useful, consider giving the repository a **star ⭐**.

Feel free to explore, learn from, and contribute to the project.

