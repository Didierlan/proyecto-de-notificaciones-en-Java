FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN javac -d . $(find . -name "*.java")

CMD ["java", "Principal"]