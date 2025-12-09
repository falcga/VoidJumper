@echo off
echo Starting VoidJumper Game...
cd /d "%~dp0"
call gradlew.bat desktop:run
pause

