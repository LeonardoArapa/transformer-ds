@echo off
cd /d "%~dp0.."
if exist out rmdir /s /q out
mkdir out\main out\test
dir /s /b java\src\*.java > out\fuentes_main.txt
dir /s /b java\test\*.java > out\fuentes_test.txt
javac -d out\main @out\fuentes_main.txt || exit /b 1
javac -cp out\main -d out\test @out\fuentes_test.txt || exit /b 1
if "%1"=="test" (
  java -cp out\main;out\test EjecutarPruebas
) else (
  java -cp out\main app.Main %*
)
