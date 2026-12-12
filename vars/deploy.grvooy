def call(Map config) {
    def envFile = config.envFile

    echo 'Pulling and deploying the tagged images on this Jenkins agent...'

    withCredentials([
        usernamePassword(
            credentialsId: config.dockerHubCred,
            usernameVariable: 'DOCKER_USER',
            passwordVariable: 'DOCKER_TOKEN'
        )
    ]) {
        withEnv(["DEPLOY_ENV_FILE=${envFile}"]) {
            sh '''
                set -eu
                trap 'docker logout >/dev/null 2>&1 || true' EXIT

                printf '%s' "$DOCKER_TOKEN" | docker login \
                    --username "$DOCKER_USER" --password-stdin

                docker compose --env-file "$DEPLOY_ENV_FILE" pull
                docker compose --env-file "$DEPLOY_ENV_FILE" up -d --remove-orphans
                docker compose --env-file "$DEPLOY_ENV_FILE" ps
            '''
        }
    }
}
