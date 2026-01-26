pipeline {
    agent any

    environment {
        APP_NAME = "spring-mock"
        COMPOSE_FILE = "docker-compose.yml"
    }

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build JAR') {
            steps {
                sh '''
                  mvn clean package -DskipTests
                '''
            }
        }

        stage('Build & Deploy (Docker Compose)') {
            steps {
                sh '''
                  docker-compose down
                  docker-compose build
                  docker-compose up -d
                '''
            }
        }

        stage('Health Check') {
            steps {
                sh '''
                  echo "Waiting for application..."
                  for i in {1..10}; do
                    if curl -f http://localhost:8082/actuator/health; then
                      echo "Application is healthy"
                      exit 0
                    fi
                    sleep 5
                  done
                  echo "Health check failed"
                  exit 1
                '''
            }
        }
    }

    post {
        success {
            echo "Deployment successful"
        }
        failure {
            echo "Deployment failed"
            sh 'docker-compose logs'
        }
        always {
            sh 'docker image prune -f'
        }
    }
}
