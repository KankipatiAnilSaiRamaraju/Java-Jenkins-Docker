
# Stage 1: Build Java application using Maven
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy Maven configuration
COPY pom.xml .

# Download dependencies
RUN mvn dependency:go-offline

# Copy Java source code
COPY src ./src

# Build WAR file
RUN mvn clean package -DskipTests

# Stage 2: Run application using Tomcat
FROM tomcat:10.1-jre17-temurin

# Remove default Tomcat applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy WAR file into Tomcat
COPY --from=build /app/target/ROOT.war \
    /usr/local/tomcat/webapps/ROOT.war

# Expose Tomcat port
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
