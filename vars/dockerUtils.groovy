def buildImage(service, tag) {
    sh "docker build -t talha884/${service}:${tag} ${service}"
}

def pushImage(service, tag) {
    sh "docker push talha884/${service}:${tag}"
}
