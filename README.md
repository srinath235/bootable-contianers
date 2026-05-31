# Read Me First
The following was discovered as part of building this project:

* Running spring boot application on containers using podman
* Running spring boot application on bootable containers using podman

# Getting Started

### Pre-requisite

* [Install podman locally](https://formulae.brew.sh/formula/podman) used homebrew to install
* [Install podman-bootc locally](https://github.com/bootc-dev/podman-bootc) documentation in github
* [Install JDK 26](https://www.oracle.com/uk/java/technologies/downloads/)

### Running locally

* Build project running below command

    `./gradlew clean build`

* Start a rootful podman machine
    
    `podman machine init --rootful`
    `podman machine start`

  * Build and run normal container

      * Build image locally from project location
        
        `podman build -t routine-container:latest -f deployment/Containerfile .`
    
      * Run image locally 
    
          `podman run -d -p 8081:8080 routine-container:latest`
      * Access the application http://localhost:8081/hello

  * Build and run bootable container

      * Build image locally from project location

        `podman build -t bootc-container:latest -f deployment/BootableContainerfile .`

      * Run image locally to test and land into VM. By this step you will be logged in to fedora VM with spring boot application running locally

        `podman-bootc run bootc-container:latest`
      * Run image locally to test and land into VM. By this step you will be logged in to fedora VM with spring boot application running locally

        `podman run -d -p 8082:8080 bootc-container:latest`
      * Access the application http://localhost:8081/hello
* Other useful podman commands

    `podman ps`
    `podman logs <container_id>`
    `podman stop/rm/pause/unpause/restart <container_id>`
