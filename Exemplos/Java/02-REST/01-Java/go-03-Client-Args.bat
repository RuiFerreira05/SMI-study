@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\Client\target

set JAR_FILE=%TARGET_DIRECTORY%\TemperatureClientREST-jar-with-dependencies.jar

set ServiceHost=localhost
set ServicePort=8080
rem set ServicePath=api
set ServicePath=TemperatureServerREST-Tomcat/api

rem set Operation=c2f
set Operation=f2c

rem set Temperature=25
set Temperature=77

set ARGS=-h %ServiceHost% -p %ServicePort% -a %ServicePath% -o %Operation% -t %Temperature%

set Command=%JAVA_BIN% -jar %JAR_FILE% %ARGS%

echo %Command%

%Command%

pause