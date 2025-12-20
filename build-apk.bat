@echo off
echo ================================================
echo Smart Keyboard - Android Build Script
echo ================================================
echo.

echo Checking for Android SDK...
if not defined ANDROID_HOME (
    echo ERROR: ANDROID_HOME not set!
    echo Please install Android Studio and set ANDROID_HOME
    pause
    exit /b 1
)

echo Android SDK found at: %ANDROID_HOME%
echo.

echo Building APK...
echo.

call gradlew.bat assembleDebug

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================================
    echo BUILD SUCCESSFUL!
    echo ================================================
    echo.
    echo APK Location:
    echo app\build\outputs\apk\debug\app-debug.apk
    echo.
    echo To install on device:
    echo 1. Connect Android device via USB
    echo 2. Run: adb install app\build\outputs\apk\debug\app-debug.apk
    echo.
    pause
) else (
    echo.
    echo ================================================
    echo BUILD FAILED!
    echo ================================================
    echo.
    echo Please check the error messages above
    pause
    exit /b 1
)
