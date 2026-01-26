pipeline {
    agent any

    enviroment{
        IMAGE_NAME = "spring-mock"
        IMAGE_TAG = "latest"
    }

    stages{

        stage('Checkout'){
            steps{
                git branch: 'main',
                    url: 'https://github.com/SemperFidel/PerfSpringMock.git'
            }
        }

        stage('Build maven'){
            steps{
                sh 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
            }
        }

        stage('Deploy Docker'){
            steps {
                sh '''
                docker-compose down
                docker-compose up -d
                '''
            }
        }

        post{
            success {
                echo  'Deployed via Docker Compose'
            }
            failure {
                echo 'Deployment failed'
            }
        }
    }
}