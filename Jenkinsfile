pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }

        stage('Build & Deploy App') {
            steps {
                sh '''
                  docker compose -f docker-compose.yml build spring-mock
                  docker compose -f docker-compose.yml up -d spring-mock
                '''
            }
        }

        stage('Health Check') {
            steps {
                sh '''
                  for i in {1..10}; do
                    if curl -f http://localhost:8082/actuator/health; then
                      echo "Application is healthy"
                      exit 0
                    fi
                    sleep 5
                  done
                  exit 1
                '''
            }
        }
    }

    post {
        failure {
            sh 'docker compose -f docker-compose.yml logs spring-mock'
        }
        always {
            sh 'docker image prune -f || true'
        }
    }
}
