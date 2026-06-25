def call() {
    dir("app") {
        sh "npm version minor --no-git-tag-version"

        def packageJson = readJSON file: 'package.json'
        def version = packageJson.version

        env.IMAGE_NAME = "${version}-${BUILD_NUMBER}"

        echo "IMAGE_NAME=${env.IMAGE_NAME}"
    }
}