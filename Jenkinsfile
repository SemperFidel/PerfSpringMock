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
