# service-reg (Eureka) - built locally instead of pulling a personal Docker Hub image.
# Build:   docker build -t service-reg .
# Or simply: docker compose up --build   (see docker-compose.yaml in companyms/companyms)

FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /build
COPY pom.xml .
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /build/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
