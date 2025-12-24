# 1. Image có sẵn Java
FROM eclipse-temurin:17-jdk-alpine

# 2. Tạo thư mục trong container
WORKDIR /app

# 3. Copy file jar vào container
COPY target/user-management.jar app.jar

# 4. Expose port
EXPOSE 8080

# 5. Lệnh chạy app
ENTRYPOINT ["java", "-jar", "app.jar"]
