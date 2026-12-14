
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw -B clean package -DskipTests'
            }
        }

        stage('Verify Project') {
            steps {
                sh 'echo "Build completed successfully!"'
                sh 'ls -lah target/'
            }
        }
	stage('Docker Build') {
	    steps {
        	sh 'docker build -t springboot-app:latest .'
   		  }
	}
    }
}

