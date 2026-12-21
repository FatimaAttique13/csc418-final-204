
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/shopcalc-1.0.jar app.jar

ENV REG_NO=204

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
