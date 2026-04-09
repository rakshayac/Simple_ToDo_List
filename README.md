
# 📝 ToDo List REST API
## 📌 Description
A simple ToDo List REST API built using Spring Boot, Spring Data JPA, and MySQL with full CRUD operations.
---
## 🚀 Features

* Create Task
* Get All Tasks
* Get Task by ID
* Update Task
* Delete Task
* Mark Task as Completed

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Postman (for testing)

---

## 📂 API Endpoints

| Method | Endpoint             | Description            |
| ------ | -------------------- | ---------------------- |
| POST   | /tasks               | Create new task        |
| GET    | /tasks               | Get all tasks          |
| GET    | /tasks/{id}          | Get task by ID         |
| PUT    | /tasks/{id}          | Update task            |
| DELETE | /tasks/{id}          | Delete task            |
| PATCH  | /tasks/{id}/complete | Mark task as completed |

---

## ⚙️ Setup

1. Clone the repository
2. Configure MySQL in `application.properties`
3. Run the Spring Boot application
4. Test APIs using Postman

---

## 📸 Sample Request (POST)

```json
{
  "title": "Learn Spring Boot",
  "description": "Practice REST API",
  "completed": false
}
```

---

## 👨‍💻 Author

C Rakshaya

