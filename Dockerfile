FROM gradle:8-jdk21-alpine AS builder
WORKDIR /app

COPY gradlew .
COPY gradle ./gradle
COPY build.gradle settings.gradle* ./
COPY src ./src

RUN chmod +x ./gradlew

RUN ./gradlew bootJar --no-daemon --refresh-dependencies --info

FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

COPY --from=builder /app/build/libs/*.jar meliapp.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/meliapp.jar"]

