@echo off
REM Compile and run the study guide using IntelliJ IDEA's bundled JDK.
REM Use this when plain "javac" is not available on PATH.

powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0compile-run.ps1"
