# Multi-stage build: Angular UI + Spring Boot in one image

# 1) Build Angular frontend and place assets into Spring resources/static
FROM node:18-alpine AS ui-builder
WORKDIR /app
# Copy entire repo so Angular can emit to ../resources/static as configured
COPY . .
WORKDIR /app/src/main/UI
RUN npm ci \
 && npm run build

# 2) Build Spring Boot backend (includes compiled Angular assets)
FROM maven:3.9-eclipse-temurin-17 AS backend-builder
WORKDIR /app
COPY --from=ui-builder /app /app
# Use MVN wrapper if preferred; here use maven image's mvn
RUN mvn -B -DskipTests -Dexec.skip=true clean package

# 3) Runtime image
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=backend-builder /app/target/*.jar /app/app.jar

# Spring Boot default is 8080; many clouds inject $PORT
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
