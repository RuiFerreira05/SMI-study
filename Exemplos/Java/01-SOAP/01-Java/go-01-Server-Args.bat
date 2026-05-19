@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\Server\target

set JAR_FILE=%TARGET_DIRECTORY%\TemperatureServerSOAP-jar-with-dependencies.jar

set Port=12345

set Args=-p %Port%

set Command=%JAVA_BIN% -jar %JAR_FILE% %Args%

echo %Command%

start %Command%

