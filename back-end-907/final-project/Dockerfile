# نستخدم Java 17
FROM eclipse-temurin:17-jdk-alpine

# ننسخ الـ JAR الناتج من build
COPY target/Employees_Emails-0.0.1-SNAPSHOT.jar app.jar

# نفتح البورت اللي التطبيق شغال عليه
EXPOSE 8080

# أمر تشغيل التطبيق
ENTRYPOINT ["java", "-jar", "app.jar"]
