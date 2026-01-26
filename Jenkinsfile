pipeline {
    agent any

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
                  exit 1
                '''
            }
        }
    }

    post {
        failure {
            sh 'docker-compose logs'
        }
        always {
            sh 'docker image prune -f'
        }
    }
}
