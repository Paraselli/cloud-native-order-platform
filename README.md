# 🚀 Cloud-Native Order Platform

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Kafka](https://img.shields.io/badge/Kafka-EventDriven-black)
![AWS](https://img.shields.io/badge/AWS-Cloud-yellow)
![Docker](https://img.shields.io/badge/Docker-Containerized-blue)
![CI/CD](https://img.shields.io/badge/CI/CD-GitHubActions-purple)

---

## ⚡ What is this?

A **cloud-native, event-driven microservices platform** for order processing.

Built using:

* Spring Boot (Microservices)
* Kafka (Event Streaming)
* Redis (Caching with TTL)
* AWS (S3, SQS, SNS)
* JWT Authentication
* React Frontend
* Docker + CI/CD

---

## 🧠 Why this project matters

This is NOT a CRUD project.

It demonstrates:

* Scalable distributed system design
* Event-driven architecture
* Cloud integration with AWS
* Performance optimization using caching
* Secure API development

---

## 🏗️ Architecture Overview

Client (React)
↓
API Gateway (JWT Auth)
↓
Auth Service | Order Service | Notification Service
↓
Kafka (Event Streaming)
↓
Redis + MySQL (RDS)
↓
AWS (S3 | SQS | SNS)

---

## 🔥 Key Features

* 🔐 JWT Authentication & Authorization
* ⚡ Kafka-based event-driven communication
* 🧠 Redis caching with TTL
* ☁️ AWS cloud integration
* 🧩 Microservices architecture
* 🐳 Dockerized setup
* 🔄 CI/CD with GitHub Actions

---

## 🛠 Tech Stack

| Layer     | Technologies           |
| --------- | ---------------------- |
| Backend   | Java 17, Spring Boot   |
| Security  | Spring Security, JWT   |
| Messaging | Kafka                  |
| Cache     | Redis                  |
| Database  | MySQL                  |
| Cloud     | AWS                    |
| Frontend  | React                  |
| DevOps    | Docker, GitHub Actions |

---

## 🚀 Quick Start

git clone https://github.com/Paraselli/cloud-native-order-platform.git
cd cloud-native-order-platform
docker-compose up --build

---

## 🔐 Authentication Flow

1. Login → JWT generated
2. API Gateway validates token
3. Request routed to services

---

## 📦 Microservices

* Auth Service → Authentication & JWT
* Order Service → Order processing
* Notification Service → Event consumption
* API Gateway → Routing & Security

---

## ☁️ AWS Integration

* S3 → File storage
* SQS → Queue processing
* SNS → Notifications

---

## 📊 GitHub Stats

![GitHub followers](https://img.shields.io/github/followers/Paraselli?label=Followers\&style=social)
![GitHub stars](https://img.shields.io/github/stars/Paraselli?affiliations=OWNER%2CCOLLABORATOR\&style=social)

---

## 🧠 Skills Demonstrated

* Microservices Architecture
* Event-Driven Systems (Kafka)
* Cloud Integration (AWS)
* Backend Engineering
* System Design & Scalability

---

## 💼 Portfolio Highlight

### Cloud-Native Order Platform

* Designed a distributed system using microservices
* Implemented Kafka for async communication
* Used Redis for performance optimization
* Integrated AWS cloud services
* Built with scalability in mind

---

## 👨‍💻 Author

**Ram Paraselli**

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Profile-blue?logo=linkedin)](https://www.linkedin.com/in/ram-paraselli)

[![GitHub](https://img.shields.io/badge/GitHub-Profile-black?logo=github)](https://github.com/Paraselli)

---

## ⭐ Support

If you like this project:

⭐ Star the repo
🍴 Fork and explore
🚀 Share with others
