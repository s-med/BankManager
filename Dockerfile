# Étape 1 : Compilation avec Gradle et JDK 21
FROM gradle:8.5-jdk21 AS constructeur
WORKDIR /app
COPY . .
RUN gradle jar --no-daemon

# Étape 2 : Exécution avec JDK 21 slim
FROM openjdk:21-jdk-slim
WORKDIR /app
COPY --from=constructeur /app/build/libs/BankManager.jar .
CMD ["java", "-jar", "BankManager.jar"]