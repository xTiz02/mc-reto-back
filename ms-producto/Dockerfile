FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /build

COPY st-common/pom.xml ./st-common/pom.xml
COPY st-common/src ./st-common/src
RUN mvn -f st-common/pom.xml clean install -DskipTests -q

WORKDIR /build/ms-producto
COPY ms-producto/pom.xml .
RUN mvn dependency:go-offline -q
COPY ms-producto/src ./src
RUN mvn clean package -DskipTests -q

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=builder /build/ms-producto/target/*.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]