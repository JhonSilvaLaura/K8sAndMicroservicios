@echo off
echo ========================================
echo  Student Service - Puerto 8080
echo ========================================
set SERVER_PORT=8080
set COURSE_SERVICE_URL=http://localhost:8090
java -jar target\Student-0.0.1-SNAPSHOT.jar
