# Image d'execution legere (JRE uniquement)
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# Utilisateur non-root (principe du moindre privilege)
RUN groupadd --system spring && useradd --system --gid spring spring

# Le .jar est produit avant par "mvn verify"
COPY target/taskmanager.jar app.jar
RUN chown spring:spring app.jar

USER spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
