# Image Java légère et sécurisée
FROM eclipse-temurin:21-jre-alpine

# Métadonnées
LABEL maintainer="Brice Guifo"
LABEL application="Portfolio"

# Créer un utilisateur non-root pour la sécurité
RUN addgroup -S spring && adduser -S spring -G spring

WORKDIR /app

# Copier le jar généré par Maven (nom exact basé sur pom.xml)
COPY target/*.jar app.jar

# Donner les permissions
RUN chown spring:spring app.jar

USER spring

# Exposer le port
EXPOSE 8080

# Lancer l'application avec options JVM optimisées
ENTRYPOINT ["java","-XX:+UseContainerSupport","-XX:MaxRAMPercentage=75.0","-jar","app.jar"]