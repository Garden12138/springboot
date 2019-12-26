FROM java:8-jre-alpine
#RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime

ADD emproject-back.jar /app.jar
EXPOSE 8081
ENTRYPOINT ["/usr/bin/java","-jar", "-Xmx4g", "-Xms4g", "-Xmn1536m", "-Dspring.profiles.active=uat","app.jar"]
