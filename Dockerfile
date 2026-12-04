# Stage 1: build the jar with JDK 17
FROM eclipse-temurin:17.0.21.1_2-jdk AS build
WORKDIR /workspace

COPY gradlew settings.gradle build.gradle ./
COPY gradle gradle
RUN chmod +x gradlew && ./gradlew dependencies --no-daemon

COPY src src
RUN ./gradlew bootJar --no-daemon

# Stage 2: run the jar using Java 17
FROM eclipse-temurin:17.0.21.1_2-jre
WORKDIR /app

RUN useradd --system --no-create-home spring
USER spring

COPY --from=build /workspace/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]