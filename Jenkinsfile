pipeline {
    agent any

    environment {
        JAVA_HOME = "/Library/Java/JavaVirtualMachines/jdk-21.jdk/Contents/Home"
        ANDROID_HOME = "/Users/poolakhajahussain/Library/Android/sdk"
        ANDROID_SDK_ROOT = "/Users/poolakhajahussain/Library/Android/sdk"
        PATH = "${env.PATH}:${ANDROID_HOME}/platform-tools:${ANDROID_HOME}/emulator:${ANDROID_HOME}/cmdline-tools/latest/bin"
    }

    stages {
        stage('Verify Android SDK') {
            steps {
                sh '''
                echo "ANDROID_HOME=$ANDROID_HOME"
                echo "ANDROID_SDK_ROOT=$ANDROID_SDK_ROOT"
                adb version
                adb devices
                '''
            }
        }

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

        stage('Verify Files') {
            steps {
                sh '''
        echo "WORKSPACE=$WORKSPACE"
        find "$WORKSPACE/apps" -name "*.apk"
        find "$WORKSPACE/apps" -name "*.app"
        '''
            }
        }

        stage('Start Appium Servers') {
            steps {
                script {
                    sh '''
                pkill -f appium || true
                appium --address 127.0.0.1 --port 4723 > appium-4723.log 2>&1 &
                echo $! > appium1.pid
                appium --address 127.0.0.1 --port 4724 > appium-4724.log 2>&1 &
                echo $! > appium2.pid
                sleep 15
                curl http://127.0.0.1:4723/status
                curl http://127.0.0.1:4724/status
            '''
                }
            }
        }
        stage('Parallel Execution') {
            parallel {
                stage('Android') {
                    steps {
                        sh '''
                    mvn test \
                    -Dplatform=android \
                    -Dappium.port=4723
                '''
                        // cucumber buildStatus: 'UNCHANGED', customCssFiles: '', customJsFiles: '', failedFeaturesNumber: -1, failedScenariosNumber: -1, failedStepsNumber: -1, fileIncludePattern: '**/cucumber.json', pendingStepsNumber: -1, skippedStepsNumber: -1, sortingMethod: 'ALPHABETICAL', undefinedStepsNumber: -1
                        //     sh 'mvn clean test -Dplatform=android'
                        //     -Dappium.port=4723
                    }
                }

                stage('iOS') {
                    steps {
                        sh '''
                    mvn test \
                    -Dplatform=ios \
                    -Dappium.port=4724
                '''
                    }
                }
            }
        }
    }

    post {

        always {

            echo "Stopping Appium Servers..."

            sh '''
            kill $(cat appium1.pid) || true
            kill $(cat appium2.pid) || true
        '''

            echo "Publishing Cucumber Reports..."

            cucumber(
                    buildStatus: 'UNSTABLE',
                    fileIncludePattern: '**/cucumber.json',
                    sortingMethod: 'ALPHABETICAL'
            )

            echo "Publishing Allure Reports..."

            allure(
                    includeProperties: false,
                    jdk: '',
                    results: [[path: 'allure-results']]
            )

            echo "Archiving Reports..."

            archiveArtifacts(
                    artifacts: '''
                allure-results/**/*,
                target/cucumber-reports/**/*,
                target/**/*.html,
                target/**/*.json
            ''',
                    allowEmptyArchive: true
            )
        }

        success {
            echo 'Build Passed ✅'
        }

        unstable {
            echo 'Build Unstable ⚠️'
        }

        failure {
            echo 'Build Failed ❌'
        }
    }

}
