#!/bin/sh
docker build -t images/springboot .
container=$(docker ps -a|grep springboot|awk '{print $1}')
if [ "$container" != "" ] ; then
echo delete container $container ...
docker stop $container
docker rm -f $container
fi
echo run new container ...
docker run -v /etc/timezone:/etc/timezone -v /etc/localtime:/etc/localtime -v /data/logs/springboot:/logs -d --name springboot -p 8081:8081 --restart=always images/springboot