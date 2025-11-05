@echo off
echo Compiling Cursed Path...
javac -d . src\*.java src\game\*.java src\entities\*.java src\scenes\*.java src\utils\*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    exit /b 1
)
echo Compilation successful!
echo.
echo Running Cursed Path...
java Main