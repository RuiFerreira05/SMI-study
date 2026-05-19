@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\Client\target

set JAR_FILE=%TARGET_DIRECTORY%\TemperatureClientSOAP-jar-with-dependencies.jar

set Command=%JAVA_BIN% -jar %JAR_FILE%

echo %Command%

%Command%

pause