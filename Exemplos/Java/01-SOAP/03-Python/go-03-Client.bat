@echo off
echo off

call .\environment.bat

echo Python version inside environment
%PythonBinEnv% --version

%PythonBinEnv% Client.py

pause