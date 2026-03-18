FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 1999

ENTRYPOINT ["java", "-jar", "app.jar"]