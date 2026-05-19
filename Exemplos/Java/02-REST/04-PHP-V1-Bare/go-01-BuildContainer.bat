@echo off
echo off

docker-compose -f compose-php-rest-bare.yaml -p php-apache-ws-rest-bare up -d

pause
