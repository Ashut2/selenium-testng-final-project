// DevOps Final Project - Jenkins Declarative Pipeline
// Builds the Maven project, runs the Selenium/TestNG suite, and archives
// the test reports and screenshots as build artifacts.
//
// Prerequisites on the Jenkins server/agent:
//   - JDK 17 configured (Manage Jenkins > Tools > JDK installations)
//   - Maven configured (Manage Jenkins > Tools > Maven installations)
//   - Docker installed on the agent (for the Docker-based stage)

pipeline {
    agent any

    tools {
        maven 'Maven3'   // name must match a Maven installation configured in Jenkins
        jdk 'JDK17'      // name must match a JDK installation configured in Jenkins
    }

    options {
        timestamps()
        skipDefaultCheckout(false)
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Run Selenium/TestNG Tests') {
            steps {
                sh 'mvn -B test'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t selenium-testng-final-project:${BUILD_NUMBER} .'
            }
        }
    }

    post {
        always {
            junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'screenshots/**, target/surefire-reports/**, TestExecutionProof.pdf', allowEmptyArchive: true
        }
        success {
            echo 'Build and test run completed successfully.'
        }
        failure {
            echo 'Build or tests failed - check the console output and surefire reports.'
        }
    }
}
