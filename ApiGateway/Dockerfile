# Etapa 1: compilación con Maven
FROM maven:3.9.4-eclipse-temurin-21 AS build

WORKDIR /app

# Copiamos pom y descargamos dependencias para cache
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos el código y compilamos
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: imagen final ligera
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copiamos el JAR compilado desde la etapa de build
COPY --from=build /app/target/ApiGateway-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java","-jar","app.jar"]
