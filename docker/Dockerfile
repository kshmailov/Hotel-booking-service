FROM gradle:8.10.2-jdk21 AS build
WORKDIR /home/gradle/project


COPY --chown=gradle:gradle gradlew .
COPY --chown=gradle:gradle gradle ./gradle
COPY --chown=gradle:gradle build.gradle.kts settings.gradle.kts ./


RUN ./gradlew --no-daemon dependencies


COPY --chown=gradle:gradle src ./src


RUN ./gradlew --no-daemon clean bootJar -x test



FROM eclipse-temurin:21-jre
WORKDIR /app

COPY --from=build /home/gradle/project/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]