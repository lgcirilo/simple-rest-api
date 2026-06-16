# Use an official Maven image as the base image
FROM maven:3.9.8-eclipse-temurin-21 AS build


# Set the working directory in the container
WORKDIR /app

# Copy the pom.xml and the project files to the container
COPY pom.xml .
COPY src ./src

# Build the application using Maven
RUN mvn clean package -DskipTests

# Use an official OpenJDK image as the base image for the second stage
FROM eclipse-temurin:21.0.4_7-jdk


# Set the working directory in the container
WORKDIR /app

# Copy the built JAR file from the previous stage to the container
COPY --from=build /app/target/*.jar ./simplerestapi.jar
# TODO - how to name the application jar following app name and version as defined in pom file???

# Expose the port the application runs on
EXPOSE 8080

# Set the command to run the application
CMD ["java", "-jar", "simplerestapi.jar"]