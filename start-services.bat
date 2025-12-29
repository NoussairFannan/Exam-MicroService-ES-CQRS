@echo off
echo Démarrage du système de gestion de conférences...

REM Démarrer l'infrastructure Docker
echo 1. Démarrage de l'infrastructure Docker...
docker-compose up -d

REM Attendre que les services soient prêts
echo Attente du démarrage des services Docker...
timeout /t 10 /nobreak

REM Démarrer Discovery Service
echo 2. Démarrage du Discovery Service...
start "Discovery Service" cmd /k "cd discovery-service && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer Config Service
echo 3. Démarrage du Config Service...
start "Config Service" cmd /k "cd config-service && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer API Gateway
echo 4. Démarrage de l'API Gateway...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer Keynote Command Service
echo 5. Démarrage du Keynote Command Service...
start "Keynote Command" cmd /k "cd keynote-service-command && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer Keynote Query Service
echo 6. Démarrage du Keynote Query Service...
start "Keynote Query" cmd /k "cd keynote-service-query && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer Conference Command Service
echo 7. Démarrage du Conference Command Service...
start "Conference Command" cmd /k "cd conference-service-command && mvn spring-boot:run"

timeout /t 5 /nobreak

REM Démarrer Conference Query Service
echo 8. Démarrage du Conference Query Service...
start "Conference Query" cmd /k "cd conference-service-query && mvn spring-boot:run"

echo Tous les services sont en cours de démarrage...
echo.
echo Pour arrêter Docker: docker-compose down
pause

