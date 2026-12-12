def call(Map config) {
    def envFile = config.envFile
    sh """
        docker compose --env-file '${envFile}' config --quiet
    """
}
