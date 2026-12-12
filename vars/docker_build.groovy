def call(Map config){
  def envFile = config.envFile
  def imageTag = config.imageTag?: 'latest'
  
  echo 'Building Docker images with tag ${imageTag}...'
  sh "docker compose --env-file '${envFile}' build"
}
