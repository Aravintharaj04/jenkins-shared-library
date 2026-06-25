def call() {

    withCredentials([
            usernamePassword(
                    credentialsId: 'gitlab-credentials',
                    usernameVariable: 'GIT_USER',
                    passwordVariable: 'GIT_TOKEN'
            )
    ]) {

        sh """
            git config --global user.email "your-email@gmail.com"
            git config --global user.name "Aravintharaj"

            git add .

            git commit -m "ci: version bump" || true

            git remote set-url origin https://\$GIT_USER:\$GIT_TOKEN@github.com/Aravintharaj04/jenkins-handson.git

            git push origin HEAD:master
        """
    }
}