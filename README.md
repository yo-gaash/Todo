# 📝 Todo Management API

A simple and efficient RESTful Todo application developed using **Spring Boot**, **Spring Data JPA**, and **MySQL**. The application provides CRUD operations to create, retrieve, update, and delete todo tasks through REST APIs.

---

## 🚀 Features

- Create a new Todo
- Retrieve a Todo by ID
- Retrieve all Todos
- Update existing Todos
- Delete Todos
- RESTful API architecture
- Spring Data JPA integration
- MySQL database support

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok

---

## 📂 Project Structure

```
Todo
│
├── Controller
│   └── TodoController.java
│
├── Service
│   └── TodoService.java
│
├── Repository
│   └── TodoRepository.java
│
├── Model
│   └── Todo.java
│
└── application.properties
```

---

## 📌 REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/todo` | Create a new Todo |
| GET | `/api/todo` | Get all Todos |
| GET | `/api/todo/{id}` | Get Todo by ID |
| PUT | `/api/todo/{id}` | Update Todo |
| DELETE | `/api/todo/{id}` | Delete Todo |

---

## 📦 Todo Object

```json
{
    "description": "Complete Spring Boot Project",
    "completed": false
}
```

---

## ⚙️ Installation

### Clone Repository

```bash
git clone https://github.com/yo-gaash/Todo.git
```

### Navigate to Project

```bash
cd Todo
```

### Configure Database

Update the following properties inside `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/todo
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
```

### Run Application

```bash
mvn spring-boot:run
```

Application runs on

```
http://localhost:8080
```

---

## 🧪 Sample API Request

### Create Todo

```
POST /api/todo
```

Request Body

```json
{
    "description": "Learn Spring Boot",
    "completed": false
}
```

---

## 📈 Future Enhancements

- User Authentication with Spring Security
- JWT Authentication
- Task Priorities
- Due Date Support
- Search and Filter Todos
- Pagination
- Validation using Bean Validation
- Swagger/OpenAPI Documentation
- Docker Support
- Unit Testing with JUnit & Mockito

---

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository and submit a pull request.

---

## 📄 License

This project is developed for learning purposes.
