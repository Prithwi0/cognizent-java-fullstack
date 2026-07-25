@echo off
setlocal
mvn %*
if errorlevel 1 exit /b %errorlevel%
