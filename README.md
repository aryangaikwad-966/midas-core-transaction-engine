

# 🏦 JPMorgan Chase – Software Engineering Virtual Experience (Forage)

## 📌 Project Overview
This project was completed as part of the **JPMorgan Chase Software Engineering Virtual Experience Program** on the **Forage** platform.

The application is a **Java Spring Boot backend microservice** built using an **event-driven architecture**. It processes financial transactions by consuming messages from **Apache Kafka**, validates and persists data using **Spring Data JPA** with an **H2 in-memory database**, integrates with an external **Incentive REST API**, and exposes REST endpoints to retrieve user balances.

✅ **All tasks (Task 1 – Task 5) were fully completed and successfully verified using Maven test suites.**

---

## 🛠️ Technology Stack
- Java 17
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA
- Apache Kafka
- Embedded Kafka (Testing)
- H2 In-Memory Database
- Maven
- JUnit & Spring Boot Test

---

## 🚀 Features Implemented
- Kafka consumer for high-volume transaction ingestion
- JSON deserialization into domain objects
- Transaction validation and balance checks
- Persistent storage using Spring Data JPA
- Atomic balance updates for sender and recipient
- External Incentive REST API integration using `RestTemplate`
- REST endpoint to retrieve user balance
- Clean layered backend architecture

---

## 🌐 REST API

### 🔹 Get User Balance
**Endpoint:** `/balance`  
**Method:** `GET`

**Query Parameter**
- `userId` – ID of the user

**Example Request**
```bash
GET http://localhost:33400/balance?userId=1

Example JSON Response

{
  "balance": 2500.0
}
```

---

## 🧪 Testing & Validation
```text
All functionality was validated using Maven test suites provided by the program.

Executed Tests

mvn test

Verified Scenarios
	•	Kafka message consumption using embedded Kafka
	•	Transaction deserialization and validation
	•	Database persistence and balance updates
	•	Incentive API integration
	•	REST API response correctness

Sample Verified Output

---begin output ---
1142725631254665682354316777216387420489
---end output ---

✅ All tests passed successfully.
```
---

## 📁 Project Structure
```text
src/main/java/com/jpmc/midascore
├── controller        # REST Controllers
├── component         # Kafka & database logic
├── entity            # JPA entities
├── repository        # Spring Data repositories
├── foundation        # Domain models
└── MidasCoreApplication.java
```
---

## ▶️ How to Run
```text
Prerequisites
	•	Java 17
	•	Maven

Run Incentive API (Required)

cd services
java -jar transaction-incentive-api.jar

Run Midas Core

mvn spring-boot:run

Application runs on:

http://localhost:33400

```
---

## 🎓 Learning Outcomes
	•	Event-driven backend systems using Kafka
	•	Spring Boot microservice architecture
	•	Database integration with JPA & H2
	•	External REST API consumption
	•	Backend testing with embedded infrastructure
	•	Financial transaction validation logic

---

## 📜 Certificate

This project was completed as part of the JPMorgan Chase Software Engineering Virtual Experience and is eligible for certification via Forage.

---

## 👤 Author

**Aryan Gaikwad**
Java Full Stack & Spring Boot Backend Developer | AI Backend Developer
Aspiring Software Engineer 

---
