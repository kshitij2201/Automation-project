
pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3.9.9'
    }

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Checking out source code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Selenium Automation Framework'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Executing TestNG Automation Tests'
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

            junit allowEmptyResults: true,
                  testResults: '**/target/surefire-reports/*.xml'

            archiveArtifacts artifacts: 'test-output/**, failure_screenshots/**',
                             allowEmptyArchive: true
        }

        success {
            echo 'Build completed successfully!'
        }

        failure {
            echo 'Build failed!'
        }

        cleanup {
            echo 'Pipeline execution completed.'
        }
    }
}
