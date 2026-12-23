@echo off
cd /d "%~dp0"
chcp 1251 > nul
if "%~1"=="" (echo Usage: run.cmd path\to\app.properties & exit /b 1)
call mvn -q compile dependency:copy-dependencies
if errorlevel 1 exit /b 1
java -cp "target\classes;target\dependency\*" ua.edu.sumdu.j2se.clothes.Main "%~1"
