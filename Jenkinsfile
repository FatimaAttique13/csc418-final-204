
pipeline {
    agent any

    triggers {
        pollSCM('H/2 * * * *')
    }

    environment {
        IMAGE_NAME = 'shopcalc-204'
        CONTAINER_NAME = 'shopcalc-204'
        APP_PORT = '8204'
        REG_NO = '204'
    }

    stages {
        stage('Build and Test') {
            steps {
                echo 'Building and testing ShopCalc...'
                sh 'mvn clean test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/*.xml',
                          allowEmptyResults: true
                }
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging the Java application...'
                sh 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Build Docker Image') {
            steps {
                echo 'Building Docker image...'
                sh '''
                    docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} .
                    docker tag ${IMAGE_NAME}:${BUILD_NUMBER} ${IMAGE_NAME}:latest
                '''
            }
        }

        stage('Manual Approval') {
            steps {
                timeout(time: 2, unit: 'MINUTES') {
                    input message: 'Approve deployment of ShopCalc?',
                          ok: 'Deploy'
                }
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying ShopCalc...'
                sh '''
                    docker rm -f ${CONTAINER_NAME} || true

                    docker run -d \
                      --name ${CONTAINER_NAME} \
                      --restart unless-stopped \
                      -p ${APP_PORT}:8080 \
                      -e REG_NO=${REG_NO} \
                      ${IMAGE_NAME}:${BUILD_NUMBER}
                '''
            }
        }

        stage('Smoke Test') {
            steps {
                echo 'Testing deployed application...'
                sh '''
                    for i in $(seq 1 15); do
                        if curl -fsS "http://localhost:${APP_PORT}/health"; then
                            break
                        fi
                        sleep 2
                    done

                    test "$(curl -fsS "http://localhost:${APP_PORT}/score?x=5")" = "49"

                    test "$(curl -fsS "http://localhost:${APP_PORT}/score?x=2")" = "25"

                    echo "Both smoke tests passed!"
                '''
            }
        }

        stage('Cleanup') {
            steps {
                echo 'Removing unused Docker images...'
                sh 'docker image prune -f'
            }
        }
    }

    post {
        success {
            echo 'ShopCalc pipeline completed successfully!'
        }

        failure {
            echo 'ShopCalc pipeline failed. Check the stage logs.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
