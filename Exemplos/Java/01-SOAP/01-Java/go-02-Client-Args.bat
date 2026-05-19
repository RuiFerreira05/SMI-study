@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\Client\target

set JAR_FILE=%TARGET_DIRECTORY%\TemperatureClientSOAP-jar-with-dependencies.jar

set Host=localhost

set Port=12345

rem set EndPointName=ConversorTemperaturaService.php?wsdl
set EndPointName=temperatura?wsdl

set Args=-h %Host% -p %Port% -n %EndPointName%

set Command=%JAVA_BIN% -jar %JAR_FILE% %ARGS%

echo %Command%

%Command%

pause