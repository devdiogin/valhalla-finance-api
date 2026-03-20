FROM maven:3.9.14-eclipse-temurin-21-alpine AS BUILD
WORKDIR /app
COPY . .
RUN mvn clean package -DskipTests

# Runtime
FROM eclipse-temurin:21-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]