def call(String dockerHubCred, String envFile){
  echo 'Building Docker images...'
      withCredentials([usernamePassword(
          credentialsId: "${dockerHubCred}",
          usernameVariable: 'DOCKER_USER',
          passwordVariable: 'DOCKER_TOKEN'
      )]) {
          sh '''
              docker compose --env-file '${envFile}' build
          '''
      }
}
