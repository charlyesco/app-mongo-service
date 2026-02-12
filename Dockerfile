# Stage 1: Build
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom files
COPY pom.xml .
COPY domain/pom.xml domain/
COPY service/pom.xml service/
COPY api/pom.xml api/
COPY controller/pom.xml controller/
COPY application/pom.xml application/
COPY client/pom.xml client/

# Download dependencies
RUN mvn dependency:go-offline -B

# Copy source code
COPY domain/src domain/src
COPY service/src service/src
COPY api/src api/src
COPY controller/src controller/src
COPY application/src application/src
COPY client/src client/src

# Build the application
RUN mvn clean package -DskipTests

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Copy the built jar from the build stage
COPY --from=build /app/application/target/*.jar app.jar

# Expose port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
