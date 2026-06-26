FROM eclipse-temurin:25-jdk-alpine
LABEL authors="Gerardo Miguel Zamora Jimenez"
ARG JAR_FILE=target/Reservaciones-0.0.1-SNAPSHOT.jar
COPY ${JAR_FILE} reservaciones.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "reservaciones.jar"]