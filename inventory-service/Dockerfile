# Сборка (контекст - корень проекта)
FROM gradle:8.14-jdk21 AS build
WORKDIR /app
COPY *.gradle.kts ./
COPY proto/ proto/
COPY inventory-service/ inventory-service/
COPY order-service/ order-service/
RUN --mount=type=cache,target=/home/gradle/.gradle gradle --no-daemon --max-workers=2 :inventory-service:bootJar :order-service:bootJar

# Запуск
FROM eclipse-temurin:21-jre
COPY --from=build /app/inventory-service/build/libs/inventory-service.jar /app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]
