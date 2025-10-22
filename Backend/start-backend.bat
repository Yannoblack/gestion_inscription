@echo off
REM Script de demarrage du Backend
REM Usage: start-backend.bat

echo.
echo ============================================
echo   Demarrage du Backend
echo ============================================
echo.

REM Verifier si le port 8080 est deja utilise
echo [1/3] Verification du port 8080...
netstat -ano | findstr :8080 >nul 2>&1
if %errorlevel% equ 0 (
    echo    [WARNING] Port 8080 deja utilise !
    echo    Voulez-vous arreter le processus existant ? (O/N)
    set /p choice=
    if /i "%choice%"=="O" (
        for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8080 ^| findstr LISTENING') do (
            echo    Arret du processus PID: %%a
            taskkill /PID %%a /F >nul 2>&1
        )
        timeout /t 2 /nobreak >nul
    )
)
echo    [OK] Port 8080 disponible
echo.

REM Verifier PostgreSQL
echo [2/3] Verification de PostgreSQL...
netstat -ano | findstr :5432 >nul 2>&1
if %errorlevel% equ 0 (
    echo    [OK] PostgreSQL en cours d'execution
) else (
    echo    [WARNING] PostgreSQL non detecte sur le port 5432
    echo    L'application utilisera H2 (base de donnees en memoire)
)
echo.

REM Demarrer le Backend
echo [3/3] Demarrage du Backend...
echo.
echo ============================================
echo   Backend : http://localhost:8080
echo   Swagger : http://localhost:8080/swagger-ui.html
echo   Health  : http://localhost:8080/actuator/health
echo ============================================
echo.
echo Appuyez sur Ctrl+C pour arreter le serveur
echo.

REM Lancer Maven
mvnw spring-boot:run

