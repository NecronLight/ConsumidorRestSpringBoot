FROM eclipse-temurin:17-jdk-jammy as builder

WORKDIR /app

COPY pom.xml .
COPY src /app/src

RUN ./mvnw clean package -DskipTests

FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

COPY --from=builder /app/target/*.jar defesa-consumidor-api.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "defesa-consumidor-api.jar"]
