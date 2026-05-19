@echo off
echo off

docker-compose -f compose-php-soap.yaml -p php-apache-ws-soap up -d

pause
