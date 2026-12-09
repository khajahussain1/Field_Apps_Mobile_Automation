pipeline {
    agent any

    environment {
        apps = '/Users/poolakhajahussain/.jenkins/workspace/Selenium-Cucumber-Pipeline/apps/AndroidApps/Android.SauceLabs.apk'

    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                        url: 'https://github.com/khajahussain1/Field_Apps_Mobile_Automation.git'
            }
        }

        stage('Verify') {
            steps {
                sh '''
                pwd
                ls -la
                find . -name pom.xml
                '''
            }
        }
        stage('Parallel Execution') {

            parallel {

                stage('Android') {
                    steps {
                        sh 'mvn clean test -Dplatform=android'
                    }
                }

                // stage('iOS') {
                //     steps {
                //         sh 'mvn clean test -Dplatform=ios'
                //     }
                // }
            }
        }
    }
}