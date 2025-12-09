@echo off
title Mini-Compilateur PHP - TP Compilation

echo ================================================
echo      MINI-COMPILATEUR PHP
echo ================================================
echo Auteur : [ziri sabrina]
echo Module : Compilation
echo Année  : 2024-2025
echo ================================================
echo.

echo Étape 1 : Compilation du projet...
javac src/*.java src/lexer/*.java src/parser/*.java src/errors/*.java
if %errorlevel% neq 0 (
    echo  Erreur de compilation !
    pause
    exit /b 1
)

echo  Compilation réussie
echo.

echo Étape 2 : Exécution avec le fichier test.txt...
echo.
java Main test.txt

echo.
echo ================================================
echo Fin de l'exécution.
echo.
pause