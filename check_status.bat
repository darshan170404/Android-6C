@echo off
cd /d "%~dp0"
set "PATH=%PATH%;C:\Program Files\Git\cmd;C:\Program Files (x86)\Git\cmd"
echo Checking commit count...
git rev-list --count HEAD
echo.
echo Recent log:
git log --oneline -n 3
echo.
echo Status:
git status
echo.
echo Remote:
git remote -v
