@echo off
echo ========================================
echo   Starting Coffee Shop Backend
echo ========================================
cd /d "%~dp0coffee-management-system"
echo.
echo Starting Spring Boot application on port 8081...
echo.
mvn spring-boot:run
