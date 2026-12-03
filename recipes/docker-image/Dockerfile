FROM jbangdev/jbang-action:0.141.0 AS build
WORKDIR /work
COPY app.java .
RUN jbang export fatjar --java 17 --output app.jar app.java

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /work/app.jar ./app.jar
USER 10001
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
