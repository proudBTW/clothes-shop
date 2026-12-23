@echo off
cd /d "%~dp0"
chcp 1251 > nul
call mvn -q compile
if errorlevel 1 exit /b 1
java -cp target\classes ua.edu.sumdu.j2se.clothes.Main
