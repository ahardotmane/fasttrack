# --- build stage ---
FROM maven:3.9.6-eclipse-temurin-17 as builder

WORKDIR /usr/src/app

COPY . .

RUN mvn clean package -DskipTests

# --- run stage ---
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /usr/app

COPY --from=builder /usr/src/app/target/*.war ./app.war

EXPOSE 8080

CMD ["java", "-Dspring.profiles.active=prod", "-jar", "app.war"]
