@echo off
echo Building FundsChecker APK...
echo.

REM Check if ANDROID_HOME is set
if "%ANDROID_HOME%"=="" (
    echo ERROR: ANDROID_HOME environment variable is not set
    echo Please install Android Studio or set ANDROID_HOME to your Android SDK location
    echo Example: set ANDROID_HOME=C:\Users\%USERNAME%\AppData\Local\Android\Sdk
    pause
    exit /b 1
)

REM Build the debug APK
call gradlew.bat assembleDebug

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ✅ APK built successfully!
    echo Location: app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo To install on your phone:
    echo 1. Enable "Developer Options" and "USB Debugging" on your Android phone
    echo 2. Connect your phone via USB
    echo 3. Run: gradlew.bat installDebug
    echo.
    echo Or copy the APK file to your phone and install manually
) else (
    echo.
    echo ❌ Build failed. Please check the error messages above.
)

pause