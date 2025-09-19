FROM gradle:8.9-jdk21 AS build

WORKDIR /code

COPY build.gradle settings.gradle ./
COPY gradlew ./gradlew
COPY gradle ./gradle

COPY credit-application-service ./credit-application-service
COPY credit-processing-service ./credit-processing-service

RUN ./gradlew :credit-application-service:bootJar --no-daemon

FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

COPY --from=build /code/credit-application-service/build/libs/credit-application-service-*.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
