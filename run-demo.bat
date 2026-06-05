@echo off
REM Compile the project and run one selected demo.

if "%~1"=="" (
    echo Usage: run-demo.bat demo-id
    exit /b 1
)

powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0run-demo.ps1" -DemoId "%~1"

