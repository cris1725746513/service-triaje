@echo off
echo ================================================
echo   SERVICIO DE TRIAJE - INICIO
echo ================================================
echo.

echo [1/3] Levantando base de datos PostgreSQL...
docker-compose up -d
echo.

echo Esperando que PostgreSQL esté listo...
timeout /t 10 /nobreak > nul
echo.

echo [2/3] Verificando estado de PostgreSQL...
docker-compose ps
echo.

echo [3/3] Iniciando aplicación Quarkus en modo desarrollo...
echo.
echo La aplicación estará disponible en: http://localhost:8080
echo.
echo Endpoints disponibles:
echo   - GET  http://localhost:8080/api/triaje/hospitales-disponibles?especialidad=Cardiologia^&nivelUrgencia=GRAVE
echo   - GET  http://localhost:8080/api/triaje/health
echo.
echo Presiona Ctrl+C para detener la aplicación
echo ================================================
echo.

call mvnw.cmd quarkus:dev

