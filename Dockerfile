FROM eclipse-temurin:21-jdk
MAINTAINER Erkebulan
COPY backend.jar my-endterm.jar
ENTRYPOINT ["java","-jar","my-endterm.jar"]