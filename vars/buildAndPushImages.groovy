def call() {

    withCredentials([
            usernamePassword(
                    credentialsId: 'docker-credentials',
                    usernameVariable: 'USER',
                    passwordVariable: 'PASS'
            )
    ]) {

        sh """
            docker build -t aravintharaj04/nodejs-repo:${IMAGE_NAME} .
            echo \$PASS | docker login -u \$USER --password-stdin
            docker push aravintharaj04/nodejs-repo:${IMAGE_NAME}
        """
    }
}