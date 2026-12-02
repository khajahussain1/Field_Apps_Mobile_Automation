pipeline {
    agent any

    environment {
        BROWSERSTACK_USERNAME = credentials('browserstack-username')
        BROWSERSTACK_ACCESS_KEY = credentials('browserstack-access-key')

        ANDROID_APP = './apps/MyAndroidApp.apk'
        IOS_APP = './apps/MyIOSApp.ipa'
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