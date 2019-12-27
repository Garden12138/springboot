FROM java:8
RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime

ADD springboot-0.0.1-SNAPSHOT.jar.jar /app.jar
EXPOSE 8080
ENTRYPOINT ["/usr/bin/java","-jar", "-Xmx4g", "-Xms4g", "-Xmn1536m", "-Dspring.profiles.active=test","app.jar"]
