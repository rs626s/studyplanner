FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM tomcat:10.1.53-jdk17-temurin
RUN groupadd -r appuser && useradd -r -g appuser appuser

RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war
RUN chown -R appuser:appuser /usr/local/tomcat
USER appuser
EXPOSE 8080
CMD ["catalina.sh", "run"]