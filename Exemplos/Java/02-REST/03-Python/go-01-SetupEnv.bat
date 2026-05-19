@echo off
echo off

call .\environment.bat

setlocal enableextensions enabledelayedexpansion

echo Creating Python environment...
%PythonBin% -m venv %Directory_PythonEnv%

echo Updating pip...
%PythonBinEnv% -m pip install --upgrade pip

echo Installing Python/Flask modules...
%PipBinEnv% install -r .\requirements.txt

pause
