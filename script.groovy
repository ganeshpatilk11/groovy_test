pipeline {
    agent any

    stages
        stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/ganeshpatilk11/groovy_test.git'
            }
        }    
    stages {
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}