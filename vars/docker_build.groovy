def call(Map config) {
    def envFile = config.envFile
    def imageTag = config.imageTag ?: 'latest'

    echo "Building Docker images with tag ${imageTag}"

    withCredentials([usernamePassword(
        credentialsId: config.dockerHubCred,
        usernameVariable: 'DOCKER_USER',
        passwordVariable: 'DOCKER_TOKEN'
    )]) {
        sh """
            set -eu
            DOCKER_USER=\$DOCKER_USER IMAGE_TAG='${imageTag}' \
                docker compose --env-file '${envFile}' build
        """
    }
}
