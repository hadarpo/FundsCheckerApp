@echo off
echo.
echo ============================================
echo   FundsChecker APK Builder Setup
echo ============================================
echo.
echo Step 1: Create GitHub Repository
echo --------------------------------
echo 1. Go to: https://github.com/new
echo 2. Repository name: FundsCheckerApp
echo 3. Make it PUBLIC (for free GitHub Actions)
echo 4. DON'T initialize with README
echo 5. Click "Create repository"
echo.
echo Step 2: Copy YOUR repository URL
echo --------------------------------
echo After creating the repo, GitHub will show you a URL like:
echo   https://github.com/YOURUSERNAME/FundsCheckerApp.git
echo.
set /p REPO_URL="Paste your GitHub repository URL here: "

if "%REPO_URL%"=="" (
    echo No URL provided. Exiting...
    pause
    exit /b 1
)

echo.
echo Step 3: Pushing code to GitHub...
echo --------------------------------

git remote add origin %REPO_URL%
git branch -M main
git push -u origin main

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ SUCCESS! Your code is now on GitHub!
    echo.
    echo Step 4: Get your APK
    echo -------------------
    echo 1. Go to your GitHub repository
    echo 2. Click "Actions" tab
    echo 3. Wait for the build to complete (2-3 minutes)
    echo 4. Download the APK from "Artifacts"
    echo.
    echo Your APK will be ready to install on your Android phone!
) else (
    echo.
    echo ❌ Push failed. Please check:
    echo - Your GitHub repository URL is correct
    echo - You have permission to push to the repository
    echo - Your Git credentials are set up
)

echo.
pause