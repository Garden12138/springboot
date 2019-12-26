#!/bin/sh
cd /data/dockerfile/emproject-back
docker build -t oppein/emproject-back .
aa=$(docker ps -a|grep emproject-back|awk '{print $1}')
if [ "$aa" != "" ] ; then
echo delete $aa ...
docker rm -f $aa
fi
echo run new CONTAINER ...

docker run  -e MYSQL_URL="jdbc:mysql://10.10.133.171:3306/gcpm?allowMultiQueries=true&useUnicode=true&characterEncoding=UTF-8&useSSL=false&serverTimezone=Asia/Shanghai" \
            -e MYSQL_USER="root" \
            -e MYSQL_PASS="Root@123456" \
            -e REDIS_HOST=10.10.133.172 \
            -e REDIS_DB="0" \
            -e REDIS_PASS="Moria123" \
            -v /etc/localtime:/etc/localtime \
            -v /data/logs/emproject-back:/logs \
            -d --name emproject-back -p 8081:8081 \
            --restart=always oppein/emproject-back