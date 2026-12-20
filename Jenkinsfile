
            
               
pipeline {
    agent any

    tools {
        jdk 'jdk11'
        maven 'Maven'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/IndhuMurugesan12/shopping-cart.git'
            }
        }

        stage('Maven Build') {
            steps {
                sh '''
                docker stop shopping-cart-container || true
                trap 'docker start shopping-cart-container || true' EXIT
                mvn clean verify
                '''
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                    mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar \
                    -Dsonar.projectKey=shopping-cart \
                    -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                    '''
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t shopping-cart:latest .'
            }
        }

        stage('Deploy Application') {
            steps {
                sh '''
                docker rm -f shopping-cart-container || true
                docker run -d --name shopping-cart-container -p 8070:8070 shopping-cart:latest
                '''
            }
        }
    }
}
