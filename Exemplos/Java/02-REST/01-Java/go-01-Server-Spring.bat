@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\Server-Spring\target

set JAR_FILE=%TARGET_DIRECTORY%\TemperatureServerREST-Spring.jar

set Command=%JAVA_BIN% -jar %JAR_FILE%

echo %Command%

start %Command%

pause