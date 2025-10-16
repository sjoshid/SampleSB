FROM eclipse-temurin:17-jdk-focal
WORKDIR /app
COPY target/SampleSB.jar SampleSB.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","SampleSB.jar","--spring.profiles.active=k8s"]
