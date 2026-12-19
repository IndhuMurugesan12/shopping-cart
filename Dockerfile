FROM eclipse-temurin:11-jre

WORKDIR /app

COPY target/shopping-cart-1.0.jar app.jar

EXPOSE 8070

CMD ["java", "--add-modules", "jdk.httpserver", "-jar", "app.jar"]
