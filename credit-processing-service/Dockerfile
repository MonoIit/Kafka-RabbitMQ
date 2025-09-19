FROM gradle:8.9-jdk21 AS build

WORKDIR /code

COPY build.gradle settings.gradle ./
COPY gradlew ./gradlew
COPY gradle ./gradle

COPY credit-processing-service ./credit-processing-service
COPY credit-application-service ./credit-application-service

RUN ./gradlew :credit-processing-service:bootJar --no-daemon

FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

COPY --from=build /code/credit-processing-service/build/libs/credit-processing-service-*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
