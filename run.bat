@echo off
REM Run the application (requires bin compiled)
IF NOT EXIST bin (
  echo bin directory not found. Run build.bat first.
  exit /b 1
)

REM Default: run with no additional jars (uses fallback store if no DB)
java -cp bin com.hospital.app.Main
