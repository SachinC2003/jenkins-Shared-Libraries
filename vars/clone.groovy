def call(Map config){
    echo("Cloning the repo...")
    git url: config.url, branch: config.branch
}
