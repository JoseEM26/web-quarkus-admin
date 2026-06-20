# ================================================================
# Stage 1: Build — Maven + JDK 21
# ================================================================
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app

# Descarga dependencias primero (aprovecha cache de capas)
COPY pom.xml .
RUN mvn dependency:go-offline -B -q

# Compila y empaqueta (fast-jar, sin tests)
COPY src ./src
RUN mvn package -DskipTests -B -q

# ================================================================
# Stage 2: Runtime — solo JRE 21 alpine
# ================================================================
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Estructura del fast-jar de Quarkus
COPY --from=builder /app/target/quarkus-app/lib/           ./lib/
COPY --from=builder /app/target/quarkus-app/*.jar          ./
COPY --from=builder /app/target/quarkus-app/app/           ./app/
COPY --from=builder /app/target/quarkus-app/quarkus/       ./quarkus/

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "quarkus-run.jar"]
