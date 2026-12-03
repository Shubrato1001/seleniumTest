pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out project source...'
                // If using a Git repository in the Pipeline job, Jenkins checks it out automatically
                // or you can use: checkout scm
            }
        }

        stage('Compile') {
            steps {
                bat 'mvn -B clean test-compile'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                bat 'mvn -B test -Dheadless=true'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
        success {
            echo 'Selenium test suite passed.'
        }
        failure {
            echo 'Selenium test suite failed. Check console output and test reports.'
        }
    }
}