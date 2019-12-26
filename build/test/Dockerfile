FROM java:8
#RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime
RUN  echo 'Asia/Shanghai' >/etc/timezone
ADD emproject-back.jar /app.jar
EXPOSE 8081
ENTRYPOINT ["/usr/bin/java","-jar", "-Xmx4g", "-Xms4g", "-Xmn1536m", "-Dspring.profiles.active=test","app.jar"]