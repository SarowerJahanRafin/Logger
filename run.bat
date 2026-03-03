@echo off
REM Run script for Log Parser Application

if "%1"=="" (
    echo Usage: run.bat ^<log-file^> [--sort]
    echo.
    echo Examples:
    echo   run.bat log-parser-sample-file.log
    echo   run.bat log-parser-sample-file.log --sort
    exit /b 1
)

java -cp out net.therap.LogParserApplication %*

