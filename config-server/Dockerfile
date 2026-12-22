FROM eclipse-temurin:26-jdk AS builder

WORKDIR /app

COPY mvnw /app
COPY mvnw.cmd /app
COPY src /app/src
COPY .mvn /app/.mvn
COPY pom.xml /app/pom.xml
RUN /app/mvnw clean install -DskipTests

ENV myvar=123



FROM eclipse-temurin:26-jdk AS runner

WORKDIR /app1

COPY --from=builder /app/target/*.war /app1/app.war


ENTRYPOINT ["sh", "-c", "java -jar /app1/app.war"]

