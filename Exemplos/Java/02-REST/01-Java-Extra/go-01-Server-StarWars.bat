@echo off
echo off

call ..\..\environment.bat

set TARGET_DIRECTORY=.\StarWars\target

set JAR_FILE=%TARGET_DIRECTORY%\ServiceStarWarsREST-jar-with-dependencies.jar

set Command=%JAVA_BIN% -jar %JAR_FILE%

echo %Command%

start %Command%

pause