# Log Monitoring System

A Spring Boot based log monitoring application deployed on AWS EC2 with a complete CI/CD pipeline using Jenkins.

This project demonstrates real-world DevOps practices including automated builds, deployments, service management and low-resource optimization on AWS Free Tier.
---

## 🚀 Features

- REST APIs for log simulation (INFO / ERROR)
- Spring Boot backend
- Deployed on AWS EC2 (Ubuntu)
- Jenkins CI/CD pipeline for automated build & deployment
- systemd service for auto-start & auto-restart
- Memory-optimized configuration for low resource servers
- GitHub Webhook based auto deployment

---

## 🏗 Architecture

Local Machine → GitHub → Jenkins (CI/CD) → AWS EC2 → Spring Boot App
---

## 📌 API Endpoints

| Method | Endpoint        | Description |
|--------|-----------------|-------------|
| GET    | /log/info       | Returns INFO log details |
| GET    | /log/error      | Returns ERROR log details |

Example:


---

## ⚙ Tech Stack

- Java 17
- Spring Boot
- Maven
- Jenkins
- AWS EC2 (Ubuntu 22.04)
- GitHub
- Linux systemd

---

## 🔄 CI/CD Pipeline Flow

1. Developer pushes code to GitHub
2. GitHub webhook triggers Jenkins
3. Jenkins pulls latest code
4. Jenkins builds the project using Maven
5. Jenkins deploys the JAR to EC2
6. systemd restarts the application

---

## 🖥 How to Run Locally

```bash
./mvnw clean package
java -jar target/*.jar

## Project Structure

src/
 └── main/
     └── java/
target/
pom.xml
mvnw
README.md

## 👨‍💻 Author

Dwarkesh Deore
GITHUB: https://github.com/Dwarkesh-99/log-monitoring-system/
