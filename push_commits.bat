@echo off
cd /d "%~dp0"
set "PATH=%PATH%;C:\Program Files\Git\cmd;C:\Program Files (x86)\Git\cmd"

echo ==========================================
echo PUSHING 17 COMMITS TO GITHUB
echo ==========================================
echo.
echo Remote URL: https://github.com/darshan170404/Android-6C.git
echo.

git push -u origin main

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Push failed!
    echo.
    echo Please make sure:
    echo 1. You approve the GitHub Sign-in pop-up if it appears.
    echo 2. You have permission to write to this repository.
    echo.
    pause
    exit /b 1
) else (
    echo.
    echo [SUCCESS] Commits successfully uploaded to GitHub!
    echo.
    pause
)
