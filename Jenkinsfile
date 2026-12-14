
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Verify Project') {
            steps {
                sh 'echo "GitHub checkout successful!"'
                sh 'ls -lah'
            }
        }
    }
}

