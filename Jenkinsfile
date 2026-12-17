
pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9.9'
    }

    stages {
        stage('Git Checkout') {
            steps {
                echo 'Source code checkout successful'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Publishing TestNG Results'

            step([$class: 'Publisher',
                reportFilenamePattern: '**/testng-results.xml'
            ])
        }

        success {
            echo 'Build completed successfully!'
        }

        failure {
            echo 'Build failed!'
        }
    }
}
