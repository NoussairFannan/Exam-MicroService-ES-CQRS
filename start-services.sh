#!/bin/bash

echo "Démarrage du système de gestion de conférences..."

# Démarrer l'infrastructure Docker
echo "1. Démarrage de l'infrastructure Docker..."
docker-compose up -d

# Attendre que les services soient prêts
echo "Attente du démarrage des services Docker..."
sleep 10

# Démarrer Discovery Service
echo "2. Démarrage du Discovery Service..."
cd discovery-service
mvn spring-boot:run &
DISCOVERY_PID=$!
cd ..
sleep 5

# Démarrer Config Service
echo "3. Démarrage du Config Service..."
cd config-service
mvn spring-boot:run &
CONFIG_PID=$!
cd ..
sleep 5

# Démarrer API Gateway
echo "4. Démarrage de l'API Gateway..."
cd api-gateway
mvn spring-boot:run &
GATEWAY_PID=$!
cd ..
sleep 5

# Démarrer Keynote Command Service
echo "5. Démarrage du Keynote Command Service..."
cd keynote-service-command
mvn spring-boot:run &
KEYNOTE_CMD_PID=$!
cd ..
sleep 5

# Démarrer Keynote Query Service
echo "6. Démarrage du Keynote Query Service..."
cd keynote-service-query
mvn spring-boot:run &
KEYNOTE_QUERY_PID=$!
cd ..
sleep 5

# Démarrer Conference Command Service
echo "7. Démarrage du Conference Command Service..."
cd conference-service-command
mvn spring-boot:run &
CONF_CMD_PID=$!
cd ..
sleep 5

# Démarrer Conference Query Service
echo "8. Démarrage du Conference Query Service..."
cd conference-service-query
mvn spring-boot:run &
CONF_QUERY_PID=$!
cd ..

echo "Tous les services sont en cours de démarrage..."
echo "PIDs des services:"
echo "  Discovery Service: $DISCOVERY_PID"
echo "  Config Service: $CONFIG_PID"
echo "  API Gateway: $GATEWAY_PID"
echo "  Keynote Command: $KEYNOTE_CMD_PID"
echo "  Keynote Query: $KEYNOTE_QUERY_PID"
echo "  Conference Command: $CONF_CMD_PID"
echo "  Conference Query: $CONF_QUERY_PID"
echo ""
echo "Pour arrêter tous les services, utilisez: kill $DISCOVERY_PID $CONFIG_PID $GATEWAY_PID $KEYNOTE_CMD_PID $KEYNOTE_QUERY_PID $CONF_CMD_PID $CONF_QUERY_PID"
echo "Pour arrêter Docker: docker-compose down"

