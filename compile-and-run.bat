@echo off
echo ========================================
echo   KCCRS - Compile and Run Script
echo ========================================
echo.

echo [1/3] Creating bin directory...
if not exist bin mkdir bin

echo [2/3] Compiling Java files...
javac -d bin src\kccrs\models\*.java src\kccrs\datastructures\*.java src\kccrs\algorithms\*.java src\kccrs\utils\*.java src\kccrs\services\*.java src\kccrs\gui\*.java src\kccrs\Main.java

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Compilation failed!
    echo Please check for syntax errors in your Java files.
    pause
    exit /b 1
)

echo [3/3] Compilation successful!
echo.
echo Starting KCCRS application...
echo.
java -cp bin kccrs.Main

pause
