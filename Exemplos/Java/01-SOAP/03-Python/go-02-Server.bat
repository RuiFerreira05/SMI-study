@echo off
echo off

call .\environment.bat

echo Python version inside environment
%PythonBinEnv% --version

timeout 1

%PythonBinEnv% Server.py

pause
