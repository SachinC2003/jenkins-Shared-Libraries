def call(Map config){
  def envFile = config.envFile
  def imageTag = config.imageTag?: 'latest'
  
  echo "Building Docker images with tag ${config.envFile}..."
  sh "docker compose --env-file '${config.envFile}' build"
}
