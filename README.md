# Automated CI/CD Pipeline for Shopping Cart Application

## Project Overview

This project demonstrates an automated CI/CD pipeline for a Shopping Cart application using DevOps tools.

The pipeline follows these steps:

1. Code is pushed to GitHub.
2. GitHub webhook triggers Jenkins.
3. Jenkins builds the application using Maven.
4. SonarQube checks code quality.
5. Docker creates an application image.
6. Docker container runs the application.

## Tools and Technologies

- AWS EC2
- Ubuntu 24.04
- Git and GitHub
- Jenkins
- Java 11
- Maven
- SonarQube
- Docker
- GitHub Webhooks
## CI/CD Architecture

Developer → GitHub → GitHub Webhook → Jenkins → Maven Build → SonarQube Analysis → Docker Build → Docker Container → Running Application

## Project Setup

1. Created an Ubuntu EC2 instance on AWS.
2. Installed Java, Jenkins, Maven, Docker, and SonarQube.
3. Created a GitHub repository for the application.
4. Configured Jenkins to connect with GitHub.
5. Configured the CI/CD pipeline using a Jenkinsfile.
6. Integrated SonarQube for code quality analysis.
7. Built and deployed the application using Docker.

## Project Outcome

Successfully implemented an automated CI/CD pipeline using Jenkins, Maven, SonarQube, Docker, and GitHub Webhooks.

## Screenshots

### Jenkins Build Start
![Jenkins Build Start](jenkins-build-start.png)

### Jenkins Build Success
![Jenkins Build Success](jenkins-build-success.png)

### SonarQube Analysis
![SonarQube Analysis](sonarqube-analysis.png)

### Docker Containers
![Docker Containers](docker-containers.png)

### Running Application
![Shopping Cart Application](shopping-cart-application.png)

The application is automatically built and deployed whenever code changes are pushed to GitHub.

## Application Access

Application URL: http://3.27.232.75:8070

## Screenshots

### 1. Shopping Cart Homepage
![Shopping Cart Homepage](shopping-cart-homepage.png)

### 2. Shopping Cart API Explorer
![Shopping Cart Explorer](shopping-cart-explorer.png)

### 3. Health API Response
![Health API](shopping-cart-health-api.png)

### 4. Products API Response
![Products API](shopping-cart-products-api.png)

### 5. Cart API Response
![Cart API](shopping-cart-cart-api.png)


