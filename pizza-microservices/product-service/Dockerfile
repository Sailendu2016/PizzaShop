FROM openjdk:17-jdk-slim

WORKDIR /app

COPY target/product-service-1.0.0.jar product-service-1.0.0.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "product-service-1.0.0.jar"]





