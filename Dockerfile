FROM maven:3.8.4-openjdk-17 AS build
WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn package -DskipTests

FROM eclipse-temurin:17-jre-focal

WORKDIR /app
EXPOSE 8080


COPY --from=build /app/target/mongodb_with_spring_boot-0.0.1-SNAPSHOT.jar /app/app.jar


ENTRYPOINT ["java", "-jar", "app.jar"]
