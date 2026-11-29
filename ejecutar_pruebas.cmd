@echo off
title ATDD-SmartCampus
cd /d "%~dp0"
echo === Pruebas de Aceptacion ATDD - SmartCampus (Grupo C) ===
call mvn -B clean compile test
