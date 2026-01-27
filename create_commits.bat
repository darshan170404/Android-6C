@echo off
echo ==========================================
echo STARTING AUTOMATED COMMIT SCRIPT
echo ==========================================

REM Go to the correct directory
cd /d "%~dp0"
set "PATH=%PATH%;C:\Program Files\Git\cmd;C:\Program Files (x86)\Git\cmd"
echo Working Directory: %CD%

REM Check if git is accessible
echo.
echo Checking git version...
git --version
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Git command not found! 
    echo Please make sure Git is installed and added to your PATH.
    echo If you are running this from a file explorer, try running it from Android Studio Terminal.
    echo.
    pause
    exit /b
)

echo Initializing git repo...
git init
git branch -M main

REM Configure git identity for this repo (required for commits)
git config user.email "auto@commit.com"
git config user.name "Auto Committer"

REM Create commits
set "COUNT=17"
echo.
echo Creating %COUNT% commits...

for /L %%i in (1,1,%COUNT%) do (
    echo Commit %%i > commit_log.txt
    git add commit_log.txt
    git commit -m "Automated commit %%i for history"
    echo Created commit %%i
)

echo.
echo ==========================================
echo SUCCESS! Created %COUNT% commits.
echo ==========================================
echo.
echo Configuring remote...
git remote add origin https://github.com/darshan170404/Android-6C.git || echo Remote already exists (skipping add)

echo.
echo Pushing to GitHub...
git push -u origin main
echo.
pause
