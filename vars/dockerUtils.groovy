def buildImage(service, tag) {
    return docker.build("talha884/${service}:${tag}", "./${service}")
}

def pushImage(service, tag) {
    docker.image("talha884/${service}:${tag}").push()
}
