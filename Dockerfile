# Sử dụng base image là OpenJDK 17
FROM openjdk:17-jdk-slim

# Đặt thư mục làm việc bên trong container
WORKDIR /app

# Sao chép các file Maven Wrapper và pom.xml
COPY mvnw .
COPY .mvn ./.mvn
COPY pom.xml .


# Sao chép file source TỪ BÊN TRONG THƯ MỤC "ecommerce"
COPY ecommerce/src ./src
# ---- KẾT THÚC SỬA ----

# Cấp quyền thực thi cho file mvnw
RUN chmod +x mvnw

# Chuyển đổi ký tự ngắt dòng từ Windows (CRLF) sang Linux (LF)
RUN sed -i 's/\r$//' mvnw

# Build ứng dụng bằng Maven
RUN ./mvnw -B package -DskipTests

# Expose port mà ứng dụng sẽ chạy
EXPOSE 8080

# Lệnh để chạy ứng dụng khi container khởi động
ENTRYPOINT ["java", "-jar", "target/ecommerce-0.0.1-SNAPSHOT.jar"]