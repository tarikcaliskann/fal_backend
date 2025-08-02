# ------------------------
# 1) Build aşaması: sadece Temurin JDK + mvnw
# ------------------------
FROM eclipse-temurin:19-jdk AS build

# Çalışma dizini
WORKDIR /app

# Maven Wrapper + proje dosyaları
COPY mvnw ./
COPY .mvn .mvn
COPY pom.xml ./
COPY src ./src

# Wrapper’ı çalıştırılabilir yapıp paketle
RUN chmod +x mvnw \
 && ./mvnw clean package -DskipTests

# ------------------------
# 2) Run aşaması: hafif imaj
# ------------------------
FROM eclipse-temurin:19-jdk

WORKDIR /app

# Build aşamasından derlenmiş JAR’ı al
COPY --from=build /app/target/fal-bakma-backend-0.0.1-SNAPSHOT.jar app.jar

# Uygulamayı başlat
ENTRYPOINT ["java", "-jar", "app.jar"]
