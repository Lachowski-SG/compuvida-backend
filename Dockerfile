# Etapa 1: Construcción
FROM eclipse-temurin:21-jdk-jammy AS build
COPY . .
# Damos permisos de ejecución al wrapper de gradle
RUN chmod +x ./gradlew
RUN ./gradlew clean build -x test

# Etapa 2: Ejecución
FROM eclipse-temurin:21-jre-jammy
# El archivo generado por gradle suele estar en build/libs/
COPY --from=build /build/libs/inventario-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]