@echo off
REM run.bat — start the Spring Boot app using Maven Wrapper from the repo root (cmd.exe)
REM Usage: double-click or run from cmd.exe: run.bat

REM Change directory to the script folder
cd /d "%~dp0"

nREM Call the maven wrapper to run the app
call mvnw.cmd spring-boot:run

