@echo off
cd /d "%~dp0"
set "PATH=%PATH%;C:\Program Files\Git\cmd;C:\Program Files (x86)\Git\cmd"

echo ==========================================
echo FINALIZING PROJECT UPLOAD
echo ==========================================

REM 1. Add all project files (Code)
echo.
echo Adding project files...
git add .
git commit -m "Add full project code"
echo Project files committed (if any new changes).

REM 2. Ensure Remote is set
git remote add origin https://github.com/darshan170404/Android-6C.git 2>nul

REM 3. Push with Force (to ensure it overwrites empty repo issues)
echo.
echo Pushing to GitHub (this may take a moment)...
echo NOTE: A Sign-in window may appear. Please approve it.
git push -u origin main --force

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Push failed.
    echo Please check your internet and GitHub permissions.
    echo.

    exit /b 1
)

echo.
echo [SUCCESS] All code and commits pushed to GitHub!
echo.
pause
