#Stage 1:Build
#Start with a Maven image that includes JDK 25
FROM maven:3.9.12-amazoncorretto-25 AS build

#Copy source code and pom.xml file to /app folder
WORKDIR /app
COPY pom.xml .
COPY src ./src

#Build source code with maven
RUN mvn package -DskipTests

#Stage 2: Create image
# Start with Amazon Correto JDK21
FROM amazoncorretto:25.0.1
# Create folder app
WORKDIR /app
# Copy from maven:3.9.8-amazoncorretto-21 named build and rename is app.jar
COPY --from=build /app/target/*.jar app.jar

#Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]

# Equal in Terminal java -jar app.jar
