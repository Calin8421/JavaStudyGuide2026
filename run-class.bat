@echo off
REM Compile the project and run one Java main class by fully qualified class name.

if "%~1"=="" (
    echo Usage: run-class.bat fully.qualified.MainClass
    exit /b 1
)

powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0run-class.ps1" -MainClass "%~1"

