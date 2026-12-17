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

            emailext(
                subject: "SUCCESS: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    <h2 style="color:green;">Build Successful!</h2>

                    <p>Hello,</p>

                    <p>Your Selenium Automation Framework execution completed successfully.</p>
                    <p>The Extent Report is attached to this email.</p>

                    <table border="1" cellpadding="8" cellspacing="0">
                        <tr>
                            <td><b>Project</b></td>
                            <td>${env.JOB_NAME}</td>
                        </tr>
                        <tr>
                            <td><b>Build Number</b></td>
                            <td>${env.BUILD_NUMBER}</td>
                        </tr>
                        <tr>
                            <td><b>Build Status</b></td>
                            <td>SUCCESS</td>
                        </tr>
                        <tr>
                            <td><b>Build URL</b></td>
                            <td><a href="${env.BUILD_URL}">View Build</a></td>
                        </tr>
                    </table>

                    <p>Check Jenkins for TestNG results and ExtentReports.</p>

                    <p>Regards,<br>Jenkins Automation</p>
                """,
                to: "kshitijmeshram30@gmail.com",
                mimeType: 'text/html',
                attachmentsPattern: 'test-output/ExtentReport.html'
            )
        }

        failure {
            echo 'Build failed!'

            emailext(
                subject: "FAILED: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    <h2 style="color:red;">Build Failed!</h2>

                    <p>Hello,</p>

                    <p>Your Selenium Automation Framework execution has failed.</p>
                    <p>The Extent Report is attached to this email.</p>

                    <table border="1" cellpadding="8" cellspacing="0">
                        <tr>
                            <td><b>Project</b></td>
                            <td>${env.JOB_NAME}</td>
                        </tr>
                        <tr>
                            <td><b>Build Number</b></td>
                            <td>${env.BUILD_NUMBER}</td>
                        </tr>
                        <tr>
                            <td><b>Build Status</b></td>
                            <td>FAILURE</td>
                        </tr>
                        <tr>
                            <td><b>Build URL</b></td>
                            <td><a href="${env.BUILD_URL}">View Build</a></td>
                        </tr>
                    </table>

                    <p>Please check Jenkins Console Output for error details.</p>

                    <p>Regards,<br>Jenkins Automation</p>
                """,
                to: "kshitijmeshram30@gmail.com",
                mimeType: 'text/html',
                attachmentsPattern: 'test-output/ExtentReport.html'
            )
        }

        unstable {
            emailext(
                subject: "UNSTABLE: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                body: """
                    <h2 style="color:orange;">Build Unstable!</h2>

                    <p>Your Selenium automation build is unstable.</p>

                    <p>Project: ${env.JOB_NAME}</p>
                    <p>Build Number: ${env.BUILD_NUMBER}</p>
                    <p>Build URL: <a href="${env.BUILD_URL}">View Build</a></p>
                    <p>The Extent Report is attached to this email.</p>

                    <p>Please review the TestNG results.</p>
                """,
                to: "kshitijmeshram30@gmail.com",
                mimeType: 'text/html',
                attachmentsPattern: 'test-output/ExtentReport.html'
            )
        }

        cleanup {
            echo 'Pipeline execution completed.'
        }
    }
}
