def call(Map config){
   echo 'Pulling and deploying the tagged images on this Jenkins agent...'
      withCredentials([usernamePassword(
          credentialsId: config.dockerHubCred,
          usernameVariable: 'DOCKER_USER',
          passwordVariable: 'DOCKER_TOKEN'
      )]) {
          sh '''
            echo "$DOCKER_TOKEN" | docker login \
                -u "$DOCKER_USER" \
                --password-stdin
        '''

        sh """
            IMAGE_TAG='${config.imageTag}' docker compose \
                --env-file '${config.envFile}' push
        """

        sh 'docker logout'
      }
}
