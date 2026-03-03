@echo off
if "%1"=="" (
    echo Usage: run.bat ^<log-file^> [--sort]
    echo.
    echo Example:
    echo   run.bat log-parser-sample-file.log
    echo   run.bat log-parser-sample-file.log --sort
    exit /b 1
)
java -cp . LogParser %*

