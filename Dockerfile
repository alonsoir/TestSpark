# ==============================
# Stage 1: Build con Maven y JDK 8
# ==============================
FROM maven:3.9.5-eclipse-temurin-8 AS build

WORKDIR /app

# Copiar pom y código fuente
COPY pom.xml .
COPY src ./src

# Construir el JAR
RUN mvn clean package -DskipTests

# Debug: Ver qué archivos se generaron
RUN ls -la /app/target/

# ==============================
# Stage 2: Runtime con JDK 8
# ==============================
FROM eclipse-temurin:8-jdk-focal

WORKDIR /app

# Copiar el JAR compilado y las dependencias desde la etapa de build
COPY --from=build /app/target/bank-etl-spark-1.0-SNAPSHOT.jar app.jar
COPY --from=build /app/target/lib ./lib

# Copiar el directorio data con el archivo bank.csv
COPY data ./data

# Desactivar logs INFO de Spark (opcional)
ENV SPARK_LOG_LEVEL=ERROR

# Comando para ejecutar tu aplicación Spark
ENTRYPOINT ["java", "-jar", "app.jar"]