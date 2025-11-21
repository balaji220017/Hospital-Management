@echo off
REM Build script for Windows (cmd.exe)
IF EXIST bin rmdir /s /q bin
mkdir bin

REM Compile in logical order so packages resolve
javac -d bin src\com\hospital\model\*.java
javac -d bin -cp bin src\com\hospital\db\*.java
javac -d bin -cp bin src\com\hospital\store\*.java
javac -d bin -cp bin src\com\hospital\service\*.java
javac -d bin -cp bin src\com\hospital\app\*.java

IF %ERRORLEVEL% NEQ 0 (
  echo Build failed.
  exit /b %ERRORLEVEL%
)

echo Build completed. Classes are in bin\
