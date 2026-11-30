
# Etapa 1: Compilar la aplicacion con Gradle y Java 21
FROM gradle:9-jdk21 AS build

USER root
WORKDIR /app

COPY . .

RUN chmod +x gradlew && ./gradlew bootWar --no-daemon

# Etapa 2: Ejecutar la aplicacion con Java 21
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/discografia-1.war app.war

EXPOSE 10000

CMD ["sh", "-c", "java -jar app.war --server.address=0.0.0.0 --server.port=${PORT:-10000}"]
