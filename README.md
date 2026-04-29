# 🚀 API Automation Framework (SDET-Level)

![Java](https://img.shields.io/badge/Java-17-blue)
![Maven](https://img.shields.io/badge/Maven-Build-success-green)
![Cucumber](https://img.shields.io/badge/Cucumber-BDD-brightgreen)
![Allure](https://img.shields.io/badge/Allure-Reports-orange)
![CI](https://img.shields.io/badge/GitHub-Actions-blue)
[![API Automation CI](https://github.com/ankurv-07/api-automation-framework/actions/workflows/test.yml/badge.svg)](https://github.com/ankurv-07/api-automation-framework/actions/workflows/test.yml)

---

## 📌 Overview

A **production-grade API automation framework** built using modern tools and best practices.

This framework demonstrates:

* API testing
* Contract testing
* Event validation (Kafka simulation)
* Resilience (Retry + Circuit Breaker)
* CI/CD integration
* Dockerized execution
* Performance testing

---

## 🔥 Key Features

✔ Dynamic payload generation
✔ CRUD chaining (Create → Get → Update → Delete)
✔ Schema validation
✔ Contract testing (Pact)
✔ Kafka event validation (simulated)
✔ AI-based anomaly detection
✔ Retry + Circuit Breaker (Resilience4j)
✔ Thread-safe execution (parallel ready)
✔ Allure reporting
✔ Docker support
✔ GitHub Actions CI
✔ Performance testing (k6)

---

## 🏗️ Architecture

```
Cucumber (BDD)
     ↓
Step Definitions
     ↓
API Client Layer
     ↓
Resilience Layer (Retry + Circuit Breaker)
     ↓
API (ReqRes)
     ↓
Response
     ↓
Validator + AI Checks
     ↓
Kafka Event Simulation
     ↓
Allure Reporting + Pact Contracts
```

---

## 📂 Project Structure

```
api-framework/
├── client/            # API clients
├── stepdefs/          # Cucumber step definitions
├── utils/             # Utilities (Kafka, Retry, JSON, Context)
├── validation/        # API + schema validators
├── schema/            # JSON schemas
├── perf/              # k6 performance tests
├── .github/workflows/ # CI pipeline
├── Dockerfile         # Docker setup
├── pom.xml
```

---

## 🚀 How to Run

### ▶️ Run Tests

```bash
mvn clean test
```

---

## 📊 Allure Report

```bash
allure serve target/allure-results
```

---

## 🐳 Docker Execution

### Build Image

```bash
docker build -t api-framework .
```

### Run Container

```bash
docker run api-framework
```

---

## ⚡ Performance Testing (k6)

### Install k6

```bash
brew install k6
```

### Run test

```bash
k6 run perf/product-test.js
```

---

## 🤖 CI Pipeline (GitHub Actions)

Located at:

```
.github/workflows/test.yml
```

### Pipeline includes:

* Build
* Test execution
* Allure results upload

---

## 🧪 Sample Test Flow

```gherkin
Scenario: Product lifecycle

  When I create product dynamically
  Then validate product API

  When I fetch created product
  Then validate product API

  When I update the product
  Then validate product API

  When I delete the product
  Then validate product API
```

---

## 🧠 Advanced Capabilities

### 🔁 Resilience

* Retry on failures
* Circuit breaker for unstable APIs

### 📡 Kafka (Simulated)

* Event production after API call
* Consumer validation

### 🧠 AI Validation

* Detects anomalies in API response
* Flags suspicious patterns

### ⚡ Parallel Execution

* Thread-safe context using `ThreadLocal`
* Ready for multi-threaded execution

---

## ⚙️ Tech Stack

| Tool           | Purpose                      |
| -------------- | ---------------------------- |
| RestAssured    | API Testing                  |
| Cucumber       | BDD                          |
| Allure         | Reporting                    |
| Pact           | Contract Testing             |
| Kafka          | Event Validation (Simulated) |
| Resilience4j   | Retry / Circuit Breaker      |
| k6             | Performance Testing          |
| Docker         | Containerization             |
| GitHub Actions | CI/CD                        |

---

## 📸 Allure Report (Sample)

> Add screenshot here after running tests

```
docs/allure-report.png
```

---

## 🔮 Future Enhancements

* Environment config (dev/qa/prod)
* Docker-compose setup
* Real Kafka integration
* Performance thresholds in CI
* API mocking (WireMock)

---

## 👨‍💻 Author

**Ankur Vishwakarma**

---

## ⭐ Why This Project Stands Out

This is not just an API test suite — it demonstrates:

* Real backend system understanding
* Event-driven validation
* Resilience patterns
* CI/CD integration
* Production-level design

👉 This is **SDET 2 / SDET 3 / Lead-level framework quality**

---
