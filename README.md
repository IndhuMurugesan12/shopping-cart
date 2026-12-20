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

### 1. Jenkins Build Started
![Jenkins Build Started](<shopping-cart-application.png 1.png>)

### 2. Jenkins Build Successful
![Jenkins Build Successful](<shopping-cart-application.png 2.png>)

### 3. SonarQube Analysis
![SonarQube Analysis](<shopping-cart-application.png 3.png>)

### 4. Docker Container Deployment
![Docker Deployment](<shopping-cart-application.png 4.png>)

### 5. Shopping Cart Application
[Shopping Cart 1](<shopping-cart-application.png 1.png>)

![Shopping Cart 2](<shopping-cart-application.png 2.png>)

![Shopping Cart 3](<shopping-cart-application.png 3.png>)

![Shopping Cart 4](<shopping-cart-application.png 4.png>)

![Shopping Cart 5](<shopping-cart-application.png 5.png>)


![Cart API](cart-api.png)

