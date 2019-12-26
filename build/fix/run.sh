#!/bin/sh
cd /root/dockerfile/emproject-back
docker build -t oppein/emproject-back .
aa=$(docker ps -a|grep emproject-back|awk '{print $1}')
if [ "$aa" != "" ] ; then
echo delete $aa ...
docker rm -f $aa
fi
echo run new CONTAINER ...

docker run -v /etc/timezone:/etc/timezone -v /etc/localtime:/etc/localtime -v /data/logs/emproject-back:/logs -d --name emproject-back  -p 8081:8081 --restart=always oppein/emproject-back