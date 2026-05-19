@echo off
echo off

call .\environment.bat

echo Python version inside environment
%PythonBinEnv% --version

timeout 1

start %PythonBinEnv% -m swagger_server
