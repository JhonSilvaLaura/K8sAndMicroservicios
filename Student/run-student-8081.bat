@echo off
echo ========================================
echo  Student Service - Puerto 8081
echo ========================================
set SERVER_PORT=8081
set COURSE_SERVICE_URL=http://localhost:8090
echo.
echo IMPORTANTE: Asegurate de que Course Service este corriendo en 8090
echo            (o cambia COURSE_SERVICE_URL si usas otro puerto)
echo.
java -jar target\Student-0.0.1-SNAPSHOT.jar
