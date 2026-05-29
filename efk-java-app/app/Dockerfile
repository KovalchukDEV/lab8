# Build stage
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline -q
COPY src/ src/
RUN mvn package -q -DskipTests

# Runtime stage
FROM eclipse-temurin:11-jre-alpine
WORKDIR /app

# Create log directory
RUN mkdir -p /var/log/app

# Copy jar and dependencies
COPY --from=build /build/target/efk-demo-app.jar efk-demo-app.jar
COPY --from=build /build/target/dependency/ dependency/

CMD ["java", "-cp", "efk-demo-app.jar:dependency/*", "com.example.LogDemoApp"]