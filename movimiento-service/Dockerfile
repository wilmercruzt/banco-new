# Etapa 1: compila el JAR
FROM maven:3.9.6-eclipse-temurin-21 as build
WORKDIR /movimiento-service
COPY . .
RUN mvn clean package -DskipTests

# Etapa 2: imagen ligera para ejecutar el JAR
FROM openjdk:21-jdk-slim
WORKDIR /movimiento-service

# Activa el perfil docker
ENV SPRING_PROFILES_ACTIVE=docker

COPY --from=build /movimiento-service/target/movimiento-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8094
ENTRYPOINT ["java", "-jar", "app.jar"]