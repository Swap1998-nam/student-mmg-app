pipeline {
    agent any

    environment {
        APP_NAME    = 'student-app'
        IMAGE_NAME  = "your-dockerhub-username/${APP_NAME}"
        IMAGE_TAG   = "${BUILD_NUMBER}"
    }

    tools {
        maven 'Maven-3.9'   // Configure this in Jenkins Global Tools
        jdk   'JDK-17'      // Configure this in Jenkins Global Tools
    }

    stages {

        stage('Checkout') {
            steps {
                echo "📥 Cloning source code..."
                checkout scm
            }
        }

        stage('Unit Test') {
            steps {
                echo "🧪 Running unit tests..."
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Build JAR') {
            steps {
                echo "🔨 Building Spring Boot JAR..."
                sh 'mvn clean package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('Code Quality (Optional)') {
            steps {
                echo "🔍 SonarQube scan would run here..."
                // Uncomment when SonarQube is configured:
                // sh 'mvn sonar:sonar -Dsonar.host.url=http://localhost:9000'
            }
        }

        stage('Docker Build') {
            steps {
                echo "🐳 Building Docker image..."
                sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
                sh "docker tag ${IMAGE_NAME}:${IMAGE_TAG} ${IMAGE_NAME}:latest"
            }
        }

        stage('Docker Push') {
            steps {
                echo "📤 Pushing to Docker Hub..."
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh "echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin"
                    sh "docker push ${IMAGE_NAME}:${IMAGE_TAG}"
                    sh "docker push ${IMAGE_NAME}:latest"
                }
            }
        }

        stage('Deploy') {
            steps {
                echo "🚀 Deploying container..."
                sh """
                    docker stop ${APP_NAME} || true
                    docker rm   ${APP_NAME} || true
                    docker run -d \
                        --name ${APP_NAME} \
                        -p 8080:8080 \
                        --restart unless-stopped \
                        ${IMAGE_NAME}:latest
                """
            }
        }

        stage('Health Check') {
            steps {
                echo "❤️ Verifying app health..."
                sh 'sleep 15'
                sh 'curl -f http://localhost:8080/actuator/health || exit 1'
            }
        }
    }

    post {
        success {
            echo "✅ Pipeline SUCCESS — Build #${BUILD_NUMBER} deployed!"
        }
        failure {
            echo "❌ Pipeline FAILED — Check logs above."
        }
        always {
            sh "docker rmi ${IMAGE_NAME}:${IMAGE_TAG} || true"
        }
    }
}
