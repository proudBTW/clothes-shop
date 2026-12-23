@echo off
cd /d "%~dp0"
call mvn -q compile javafx:run
