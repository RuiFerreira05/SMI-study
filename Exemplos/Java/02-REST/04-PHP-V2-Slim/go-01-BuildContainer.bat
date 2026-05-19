@echo off
echo off

docker-compose -f compose-php-rest-slim.yaml -p php-apache-ws-rest-slim up -d

pause
