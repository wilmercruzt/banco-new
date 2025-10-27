FROM maven:3.9.6-eclipse-temurin-21 as build
WORKDIR /transaccion-kafka-service
COPY . .
RUN mvn clean package -DskipTests

FROM openjdk:21-jdk-slim
WORKDIR /transaccion-kafka-service
COPY --from=build /transaccion-kafka-service/target/transaccion-kafka-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8095
ENTRYPOINT ["java", "-jar", "app.jar"]
