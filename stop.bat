@echo off
echo ================================================
echo   DETENIENDO SERVICIO DE TRIAJE
echo ================================================
echo.

echo Deteniendo contenedores Docker...
docker-compose down
echo.

echo Servicios detenidos correctamente.
echo ================================================

