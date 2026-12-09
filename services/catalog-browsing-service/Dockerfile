# Multi-stage Dockerfile for Catalog Browsing Service (SVC-001)
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /workspace
COPY pom.xml .
COPY config ./config
COPY src ./src
RUN apk add --no-cache maven && mvn -B clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S catalog && adduser -S catalog -G catalog
COPY --from=build /workspace/target/catalog-browsing-service-*.jar /app/app.jar
USER catalog
EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=5s --start-period=20s --retries=3 \
  CMD wget -qO- http://localhost:8080/api/catalog/v1/health || exit 1
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
