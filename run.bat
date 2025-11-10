@echo off
REM -----------------------------
REM JDK Path - ganti sesuai JDK kamu
REM -----------------------------
set JDK_PATH=D:\JDK\jdk-24.02

REM -----------------------------
REM Compile semua Java ke folder bin
REM -----------------------------
"%JDK_PATH%\bin\javac.exe" -d bin -cp "lib\mysql-connector-j-8.1.0.jar" src\*.java

IF %ERRORLEVEL% NEQ 0 (
    echo Compile gagal!
    pause
    exit /b
)

REM -----------------------------
REM Run program
REM -----------------------------
"%JDK_PATH%\bin\java.exe" -cp "bin;lib\mysql-connector-j-8.1.0.jar" Restaurant

pause
