def call(String envFile) {
    sh 'docker compose --env-file '${envFile}' config --quiet'
}
