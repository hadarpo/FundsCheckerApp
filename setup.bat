@echo off
echo Setting up Gradle wrapper...

REM Create the gradle wrapper jar directory if it doesn't exist
if not exist "gradle\wrapper" mkdir gradle\wrapper

REM Download gradle wrapper jar if it doesn't exist
if not exist "gradle\wrapper\gradle-wrapper.jar" (
    echo Downloading Gradle wrapper...
    powershell -Command "Invoke-WebRequest -Uri 'https://github.com/gradle/gradle/raw/v8.0.0/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'"
    
    if exist "gradle\wrapper\gradle-wrapper.jar" (
        echo ✅ Gradle wrapper downloaded successfully
    ) else (
        echo ❌ Failed to download Gradle wrapper
        echo Please check your internet connection and try again
        pause
        exit /b 1
    )
) else (
    echo ✅ Gradle wrapper already exists
)

echo.
echo Setup complete! You can now run:
echo   build-apk.bat    (to build the APK)
echo.
pause