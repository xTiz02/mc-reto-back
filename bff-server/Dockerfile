FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

COPY st-common/pom.xml ./st-common/pom.xml
COPY st-common/src ./st-common/src
RUN mvn -f st-common/pom.xml clean install -DskipTests -q

WORKDIR /build/bff-server
COPY bff-server/pom.xml .
RUN mvn dependency:go-offline -q
COPY bff-server/src ./src
RUN mvn clean package -DskipTests -q

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/bff-server/target/*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"]