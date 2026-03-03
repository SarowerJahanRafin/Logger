@echo off
echo Compiling LogParser.java...
javac LogParser.java
if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo.
    echo To run:
    echo   java LogParser log-parser-sample-file.log
    echo   java LogParser log-parser-sample-file.log --sort
) else (
    echo Compilation failed!
)
pause

