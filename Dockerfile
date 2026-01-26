FROM maven:3.9.12-eclipse-temurin-21 AS maven-builder

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -Dskiptests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=maven-builder /usr/src/maven/target/*.jar app.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "app.jar"]