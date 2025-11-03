# Multi-stage build
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q -DskipTests package

FROM eclipse-temurin:11-jre
WORKDIR /app
COPY --from=build /app/target/*-jar-with-dependencies.jar /app/app.jar
# Web UI on 8080
ENV PORT=8080 \
    DB_URL=jdbc:h2:mem:studentdb;DB_CLOSE_DELAY=-1;MODE=MySQL \
    DB_USERNAME=sa \
    DB_PASSWORD= \
    HIBERNATE_DDL_AUTO=update \
    HIBERNATE_SHOW_SQL=true
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
