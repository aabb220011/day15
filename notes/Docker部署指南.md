
### notes/Docker部署指南.md

```markdown
# Docker SpringBoot 容器化部署指南

## 一、常用命令

### 镜像操作

```bash
# 构建镜像
docker build -t app-name:tag .

# 查看镜像列表
docker images

# 删除镜像
docker rmi app-name:tag

# 导出镜像
docker save -o app.tar app-name:tag

# 导入镜像
docker load -i app.tar

容器操作
# 运行容器
docker run -d --name my-app -p 8080:8080 app-name:tag

# 查看运行中的容器
docker ps

# 查看所有容器（包括停止的）
docker ps -a

# 停止容器
docker stop my-app

# 启动已停止的容器
docker start my-app

# 重启容器
docker restart my-app

# 删除容器
docker rm -f my-app

# 查看容器日志
docker logs -f my-app
docker logs --tail 100 my-app

# 进入容器内部
docker exec -it my-app /bin/bash

# 查看容器资源使用
docker stats my-app

# 查看容器详情
docker inspect my-app

二、Dockerfile编写
# 基础镜像
FROM openjdk:17-jdk-slim

# 维护者信息
LABEL maintainer="your-email@example.com"

# 设置工作目录
WORKDIR /app

# 复制jar包
COPY target/*.jar app.jar

# 暴露端口
EXPOSE 8080

# 健康检查
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
  CMD curl -f http://localhost:8080/actuator/health || exit 1

# 启动命令
ENTRYPOINT ["java", "-jar", "app.jar"]

三、常用Dockerfile指令
指令	    作用	                 示例
FROM	 指定基础镜像	         FROM openjdk:17
WORKDIR	 设置工作目录	         WORKDIR /app
COPY	 复制文件	             COPY target/*.jar app.jar
ADD	     增强版COPY，支持解压	 ADD app.tar.gz /app
RUN	     执行命令	             RUN apt-get update
ENV	     设置环境变量	         ENV JAVA_OPTS="-Xms256m"
EXPOSE	 声明端口	             EXPOSE 8080
CMD	     默认命令（可被覆盖）	  CMD ["app.jar"]

四、多阶段构建
# 构建阶段
FROM maven:3.8-openjdk-17 AS builder
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# 运行阶段
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=builder /build/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]

五、docker-compose.yml
version: '3.8'

services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/demo_db
      - SPRING_REDIS_HOST=redis
    depends_on:
      - mysql
      - redis

  mysql:
    image: mysql:8.0
    environment:
      - MYSQL_ROOT_PASSWORD=123456
      - MYSQL_DATABASE=demo_db
    ports:
      - "3306:3306"
    volumes:
      - mysql-data:/var/lib/mysql

  redis:
    image: redis:7-alpine
    ports:
      - "6379:6379"

volumes:
  mysql-data:

六、常见问题
问题	            原因	                  解决方案
容器秒退	    Jar路径错误或启动失败	  docker logs 查看日志
端口被占用	    宿主机端口已被使用	      换映射端口 -p 8081:8080 
镜像构建慢	    基础镜像太大	         使用 -slim 或 -alpine 镜像
无法连接MySQL	网络隔离	             使用docker-compose或 --network
