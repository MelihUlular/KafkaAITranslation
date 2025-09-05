FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/SpringTranslate-0.0.1-SNAPSHOT.jar app.jar
RUN apt-get update && apt-get install -y dnsutils curl && rm -rf /var/lib/apt/lists/*
ENTRYPOINT ["java","-jar","app.jar"]
