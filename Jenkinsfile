pipeline {
    agent any

    environment {
        BROWSERSTACK_USERNAME = credentials('browserstack-username')
        BROWSERSTACK_ACCESS_KEY = credentials('browserstack-access-key')

        ANDROID_APP = './apps/AndroidApps/Android.SauceLabs.apk'
        IOS_APP = './apps/IOSApps/IOS.Simulator.app'
    }

    stages {

        stage('Android') {
            steps {
                sh 'mvn clean test -Dplatform=android'
            }
        }

        stage('iOS') {
            steps {
                sh 'mvn clean test -Dplatform=ios'
            }
        }
    }
}