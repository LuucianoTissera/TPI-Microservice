# Etapa 1: compilación con Maven
FROM maven:3.9.4-eclipse-temurin-21 AS build

WORKDIR /app

# Copiamos pom y descargamos dependencias primero (para aprovechar cache)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiamos todo el proyecto y compilamos
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: imagen final más ligera
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copiamos el JAR desde la etapa de build
COPY --from=build /app/target/solicitudes-0.0.1-SNAPSHOT.jar app.jar

# Exponemos el puerto
EXPOSE 8130

# Comando de arranque
ENTRYPOINT ["java","-jar","app.jar"]
