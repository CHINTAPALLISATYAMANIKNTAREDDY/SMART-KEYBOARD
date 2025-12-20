@echo off
echo ================================================
echo Smart Keyboard - Install & Run Script
echo ================================================
echo.

set ADB_PATH=C:\Users\bobby\AppData\Local\Android\Sdk\platform-tools\adb.exe
set APK_PATH=app\build\outputs\apk\debug\app-debug.apk

echo Checking for connected devices...
"%ADB_PATH%" devices

echo.
echo Installing APK...
"%ADB_PATH%" install -r "%APK_PATH%"

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================================
    echo ✅ INSTALLATION SUCCESSFUL!
    echo ================================================
    echo.
    echo Launching Smart Keyboard app...
    "%ADB_PATH%" shell am start -n com.smartkeyboard.ime/.MainActivity
    
    echo.
    echo ✅ App launched!
    echo.
    echo Next steps:
    echo 1. In the app, tap "Enable Smart Keyboard"
    echo 2. Tap "Select Keyboard" to activate it
    echo 3. Open any app and start typing!
    echo.
) else (
    echo.
    echo ================================================
    echo ❌ INSTALLATION FAILED!
    echo ================================================
    echo.
    echo Make sure:
    echo - Device is connected via USB
    echo - USB debugging is enabled
    echo - Device is unlocked
    echo.
)

pause

