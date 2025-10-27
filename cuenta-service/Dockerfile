# Etapa 1: compila el JAR
FROM maven:3.9.6-eclipse-temurin-21 as build
WORKDIR /cuenta-service
COPY . .
RUN mvn clean package

# Etapa 2: imagen ligera para ejecutar el JAR
FROM openjdk:21-jdk-slim
WORKDIR /cuenta-service

# Activa el perfil docker
ENV SPRING_PROFILES_ACTIVE=docker

COPY --from=build /cuenta-service/target/cuenta-service-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]