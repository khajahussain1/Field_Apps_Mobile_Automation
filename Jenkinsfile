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

        stage('Verify pom.xml file') {
            steps {
                sh '''
                pwd
                ls -la
                find . -name pom.xml
                '''
            }
        }

        stage('Verify Apps') {
            steps {
                sh '''
                    echo "WORKSPACE=$WORKSPACE"

                    find "$WORKSPACE/apps" -name "*.apk" || true
                    find "$WORKSPACE/apps" -name "*.app" || true
                '''
            }
        }
        stage('Cleanup') {
            steps {
                sh '''
                    pkill -f appium || true
                    adb kill-server || true
                    adb start-server
                    sleep 5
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
                    -Dappium.port=4723 \
                    -Dcucumber.report.name=android
                '''
                    }
                }

                stage('iOS') {
                    steps {
                        sh '''
                    mvn test \
                    -Dplatform=ios \
                    -Dappium.port=4724 \
                    -Dcucumber.report.name=ios
                '''
                    }
                }
            }
        }
        stage('Verify Reports') {
            steps {
                sh '''
                    echo "======================"
                    echo "CUCUMBER REPORT FILES"
                    echo "======================"

                    find . -name "cucumber.json" || true

                    echo "======================"
                    echo "ALLURE RESULTS"
                    echo "======================"

                    find . -name "allure-results" || true

                    echo "======================"
                    echo "EXTENT REPORTS"
                    echo "======================"

                    find . -name "*.html" || true
                '''
            }
        }
    }

    post {

        always {

            echo 'Stopping Appium Servers'

            sh '''
                kill $(cat appium1.pid) || true
                kill $(cat appium2.pid) || true
            
            pkill -f appium || true
            '''
            echo 'Publishing Cucumber Reports'

            cucumber(
                    buildStatus: 'UNSTABLE',
                    fileIncludePattern: '**/cucumber-reports/**/*.json',
                    sortingMethod: 'ALPHABETICAL'
            )

            echo 'Publishing Allure Reports'

            allure(
                    includeProperties: false,
                    jdk: '',
                    results: [[path: 'allure-results']]
            )

            echo 'Publishing Extent Report'

            publishHTML([
                    allowMissing: true,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'target/ExtentReports',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'Extent Report'
            ])

            archiveArtifacts(
                    artifacts: '''
                    appium-*.log,
                    allure-results/**/*,
                    target/cucumber-reports/**/*,
                    target/ExtentReports/**/*,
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
