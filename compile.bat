@echo off
REM Compilation script for Log Parser Application

echo Compiling Log Parser Application...

javac -d out -sourcepath src/main/java ^
    src/main/java/net/therap/LogParserApplication.java ^
    src/main/java/net/therap/model/*.java ^
    src/main/java/net/therap/service/*.java ^
    src/main/java/net/therap/view/*.java ^
    src/main/java/net/therap/controller/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilation successful!
    echo Compiled classes are in the 'out' directory.
    echo.
    echo To run the application:
    echo   java -cp out net.therap.LogParserApplication log-parser-sample-file.log
    echo   java -cp out net.therap.LogParserApplication log-parser-sample-file.log --sort
) else (
    echo.
    echo Compilation failed! Please check the error messages above.
)

pause

