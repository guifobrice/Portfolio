# Image Java légère et sécurisée
FROM eclipse-temurin:21-jre-alpine

# Métadonnées (bonne pratique)
LABEL maintainer="Brice Guifo"
LABEL application="PortfolioBackend"

# Créer un utilisateur non-root (sécurité production)
RUN addgroup -S spring && adduser -S spring -G spring

WORKDIR /app

# Copier le jar généré par Maven
COPY target/PortfolioBackend-0.0.1-SNAPSHOT.jar app.jar

# Donner les permissions
RUN chown spring:spring app.jar

USER spring

# Exposer le port
EXPOSE 8080

# Options JVM optimisées pour conteneur
ENTRYPOINT ["java","-XX:+UseContainerSupport","-XX:MaxRAMPercentage=75.0","-jar","app.jar"]