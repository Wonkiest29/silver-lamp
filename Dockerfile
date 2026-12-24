FROM gradle:8.14.2-jdk17 AS build
WORKDIR /workspace
COPY . .
RUN gradle --no-daemon bootJar

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /workspace/build/libs/*.jar app.jar
EXPOSE 6500
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
