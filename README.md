#  Système de Gestion de Conférences - Architecture Microservices avec Event Sourcing et CQRS

##  Table des matières
- [Vue d'ensemble](#vue-densemble)
- [Architecture Technique](#architecture-technique)
- [Diagramme de Classes](#diagramme-de-classes)
- [Technologies Utilisées](#technologies-utilisées)
- [Structure du Projet](#structure-du-projet)
- [Services Développés](#services-développés)
- [API Endpoints](#api-endpoints)
- [Sécurité](#sécurité)
- [Contributeurs](#contributeurs)

---

##  Vue d'ensemble

Application distribuée de gestion de conférences construite selon les principes **Event Sourcing** et **CQRS** (Command Query Responsibility Segregation). Le système permet de gérer des conférences animées par des keynote speakers et de recueillir des avis (reviews) sur chaque conférence.

### Fonctionnalités principales
-  Gestion complète des Keynote Speakers (CRUD)
-  Gestion des Conférences avec système de reviews
-  Architecture événementielle avec AXON Framework
-  Séparation Command/Query pour optimisation des performances
-  Analytics en temps réel avec Kafka Streams
-  Authentification et autorisation sécurisées
-  Interface utilisateur moderne (Angular/React)

---

##  Architecture Technique

```
┌─────────────────────────────────────────────────────────────────┐
│                   Frontend (Angular/React)                      │
└──────────────────────────┬──────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────────┐
│                      Gateway Service                            │
└──────────────────────────┬──────────────────────────────────────┘
                           │
           ┌───────────────┼───────────────┐
           │               │               │
┌──────────▼─────────┐ ┌──▼───────────┐ ┌─▼──────────────────┐
│ Discovery Service  │ │Config Service│ │ Security Service   │
│    (Eureka)        │ │              │ │  (Keycloak/JWT)    │
└────────────────────┘ └──────────────┘ └────────────────────┘
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
┌───────▼──────────┐ ┌─────▼────────────┐ ┌───▼───────────────┐
│ Keynote Service  │ │Conference Service│ │Analytics Service  │
│  - Command       │ │  - Command       │ │  (Kafka Streams)  │
│  - Query         │ │  - Query         │ └───────────────────┘
└──────────────────┘ └──────────────────┘
        │                  │
        └──────────┬───────┘
                   │
        ┌──────────▼───────────┐
        │   AXON Server        │
        │  (Event Store)       │
        └──────────────────────┘
                   │
        ┌──────────▼───────────┐
        │   Kafka Broker       │
        └──────────────────────┘
                   │
        ┌──────────▼───────────┐
        │   MySQL Database     │
        └──────────────────────┘
```

### Patterns et Principes

#### Event Sourcing
Tous les changements d'état sont stockés comme une séquence d'événements dans AXON Server. Cela permet:
- Audit complet de toutes les modifications
- Rejeu d'événements pour reconstruction d'état
- Traçabilité complète

#### CQRS (Command Query Responsibility Segregation)
Séparation claire entre:
- **Command Side**: Traite les commandes de modification (Create, Update, Delete)
- **Query Side**: Optimisé pour les lectures avec base de données dénormalisée

---

##  Diagramme de Classes

### Keynote Service

```
┌─────────────────────────────┐
│      KeynoteAggregate       │
├─────────────────────────────┤
│ - id: String                │
│ - nom: String               │
│ - prenom: String            │
│ - email: String             │
│ - fonction: String          │
├─────────────────────────────┤
│ + handle(CreateKeynote)     │
│ + handle(UpdateKeynote)     │
│ + on(KeynoteCreatedEvent)   │
│ + on(KeynoteUpdatedEvent)   │
└─────────────────────────────┘
```

### Conference Service

```
┌─────────────────────────────────┐
│    ConferenceAggregate          │
├─────────────────────────────────┤
│ - id: String                    │
│ - titre: String                 │
│ - type: ConferenceType          │
│ - date: LocalDateTime           │
│ - duree: int                    │
│ - nombreInscrits: int           │
│ - score: double                 │
│ - reviews: List<Review>         │
├─────────────────────────────────┤
│ + handle(CreateConference)      │
│ + handle(AddReview)             │
│ + on(ConferenceCreatedEvent)    │
│ + on(ReviewAddedEvent)          │
└─────────────────────────────────┘

┌─────────────────────────────┐
│         Review              │
├─────────────────────────────┤
│ - id: String                │
│ - date: LocalDateTime       │
│ - texte: String             │
│ - note: int (1-5)           │
└─────────────────────────────┘

┌─────────────────────────────┐
│   ConferenceType (Enum)     │
├─────────────────────────────┤
│ - ACADEMIQUE                │
│ - COMMERCIALE               │
└─────────────────────────────┘
```

### Full Diagramme
```
                                    ┌─────────────────────┐
                                    │   <<enumeration>>   │
                                    │  ConferenceType     │
                                    ├─────────────────────┤
                                    │ ACADEMIQUE          │
                                    │ COMMERCIALE         │
                                    └─────────▲───────────┘
                                              │
                                              │ uses
                                              │
┌────────────────────────┐                    │
│   KeynoteAggregate     │                    │
├────────────────────────┤                    │
│ - id: String           │                    │
│ - nom: String          │                    │
│ - prenom: String       │                    │
│ - email: String        │                    │
│ - fonction: String     │                    │
├────────────────────────┤                    │
│ + handle(CreateKeyCmd) │                    │
│ + handle(UpdateKeyCmd) │                    │
│ + on(KeynoteCreated)   │           ┌────────┴────────────────────┐
│ + on(KeynoteUpdated)   │           │   ConferenceAggregate       │
└────────────┬───────────┘           ├─────────────────────────────┤
             │                       │ - id: String                │
             │                       │ - titre: String             │
             │                       │ - type: ConferenceType      │
             │                       │ - date: LocalDateTime       │
             │ 1                     │ - duree: int                │
             │                       │ - nombreInscrits: int       │
             │ animates              │ - score: double             │
             │                       │ - reviews: List<Review>     │
             │ 0..*                  ├─────────────────────────────┤
             │                       │ + handle(CreateConference)  │
             └──────────────────────▶│ + handle(AddReview)         │
                                     │ + on(ConferenceCreated)     │
                                     │ + on(ReviewAdded)           │
                                     └────────────┬────────────────┘
                                                  │
                                                  │ 1
                                                  │
                                                  │ contains
                                                  │
                                                  │ 0..*
                                                  │
                                                  ▼
                                     ┌─────────────────────────┐
                                     │       Review            │
                                     ├─────────────────────────┤
                                     │ - id: String            │
                                     │ - date: LocalDateTime   │
                                     │ - texte: String         │
                                     │ - note: int (1-5)       │
                                     └─────────────────────────┘
```

---

## Technologies Utilisées

### Backend
- **Java 17+**
- **Spring Boot 3.x**
- **Spring Cloud** (Gateway, Config, Discovery)
- **AXON Framework 4.x** - Event Sourcing & CQRS
- **AXON Server** - Event Store
- **Apache Kafka** - Message Broker
- **Kafka Streams** - Real-time Analytics
- **MySQL 8.x** - Base de données relationnelle
- **Eureka** - Service Discovery
- **Spring Security** - Sécurité
- **Keycloak / JWT** - Authentification OAuth2/OIDC

### Frontend
- **Angular** ou **React**
- **TypeScript**
- **Bootstrap / Tailwind CSS**

### DevOps
- **Docker & Docker Compose**
- **Maven** - Gestion des dépendances

---

## Structure du Projet

```
Exam-MicroService-ES-CQRS/
│
├── keynote-service-command/        # Service Command pour Keynotes
│   ├── src/main/java/
│   │   ├── commands/
│   │   ├── aggregates/
│   │   ├── events/
│   │   └── controllers/
│   └── pom.xml
│
├── keynote-service-query/          # Service Query pour Keynotes
│   ├── src/main/java/
│   │   ├── entities/
│   │   ├── repositories/
│   │   ├── projections/
│   │   └── controllers/
│   └── pom.xml
│
├── conference-service-command/     # Service Command pour Conférences
│   ├── src/main/java/
│   │   ├── commands/
│   │   ├── aggregates/
│   │   ├── events/
│   │   └── controllers/
│   └── pom.xml
│
├── conference-service-query/       # Service Query pour Conférences
│   ├── src/main/java/
│   │   ├── entities/
│   │   ├── repositories/
│   │   ├── projections/
│   │   └── controllers/
│   └── pom.xml
│
├── analytics-service/              # Service Analytics (Kafka Streams)
│   ├── src/main/java/
│   │   └── streams/
│   └── pom.xml
│
├── gateway-service/                # API Gateway
│   └── src/main/java/
│
├── discovery-service/              # Eureka Server
│   └── src/main/java/
│
├── config-service/                 # Configuration centralisée
│   └── src/main/java/
│
├── security-service/               # Service d'authentification
│   └── src/main/java/
│
├── frontend/                       # Application Frontend
│   └── src/
│
├── docker-compose.yml              # Orchestration des conteneurs
├── start-services.sh               # Script de démarrage (Linux/Mac)
├── start-services.bat              # Script de démarrage (Windows)
└── pom.xml                         # POM parent
```

---


## Services Développés

### 1. Keynote Service

**Command Side** 
- Création de nouveaux keynotes
- Modification des informations keynotes
- Suppression de keynotes

**Query Side** 
- Consultation de tous les keynotes
- Recherche par ID
- Filtrage par fonction

### 2. Conference Service

**Command Side** 
- Création de conférences
- Ajout de reviews
- Modification des informations
- Calcul automatique du score moyen

**Query Side** 
- Liste des conférences
- Détails d'une conférence avec ses reviews
- Filtrage par type, date
- Statistiques des conférences

### 3. Analytics Service 

Analyse en temps réel avec Kafka Streams:
- Nombre total de reviews sur fenêtre glissante de 5 secondes
- Score moyen des reviews
- Agrégations par type de conférence
- Statistiques d'inscription

### 4. Gateway Service 

Point d'entrée unique pour toutes les requêtes:
- Routage intelligent vers les microservices
- Load balancing
- Gestion CORS
- Rate limiting

### 5. Discovery Service 

Eureka Server pour la découverte de services:
- Enregistrement automatique des services
- Health checks
- Interface de monitoring

### 6. Config Service 

Gestion centralisée des configurations:
- Configurations externalisées
- Refresh dynamique
- Profils d'environnement (dev, prod)

---

## API Endpoints

### Keynote Service

#### Command API 
```http
POST   /commands/keynotes/create
PUT    /commands/keynotes/update/{id}
DELETE /commands/keynotes/delete/{id}
```

#### Query API 
```http
GET /queries/keynotes
GET /queries/keynotes/{id}
GET /queries/keynotes/search?fonction={fonction}
```

### Conference Service

#### Command API 
```http
POST /commands/conferences/create
PUT  /commands/conferences/update/{id}
POST /commands/conferences/{id}/reviews
```

#### Query API 
```http
GET /queries/conferences
GET /queries/conferences/{id}
GET /queries/conferences/{id}/reviews
GET /queries/conferences/type/{type}
GET /queries/conferences/stats
```

#### Via Gateway Service (http://localhost:8080)

##### Keynotes
- **POST** `/api/keynotes/command/keynotes` - Créer un keynote
- **PUT** `/api/keynotes/command/keynotes/{id}` - Mettre à jour un keynote
- **DELETE** `/api/keynotes/command/keynotes/{id}` - Supprimer un keynote
- **GET** `/api/keynotes/query/keynotes` - Lister tous les keynotes
- **GET** `/api/keynotes/query/keynotes/{id}` - Obtenir un keynote par ID

##### Conferences
- **POST** `/api/conferences/command/conferences` - Créer une conférence
- **PUT** `/api/conferences/command/conferences/{id}` - Mettre à jour une conférence
- **DELETE** `/api/conferences/command/conferences/{id}` - Supprimer une conférence
- **POST** `/api/conferences/command/conferences/{id}/reviews` - Ajouter une review
- **GET** `/api/conferences/query/conferences` - Lister toutes les conférences
- **GET** `/api/conferences/query/conferences/{id}` - Obtenir une conférence par ID
- **GET** `/api/conferences/query/conferences/{id}/reviews` - Obtenir les reviews d'une conférence

### Exemples de requêtes

**Créer un Keynote:**
```bash
curl -X POST http://localhost:8080/api/commands/keynotes/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "nom": "Youssfi",
    "prenom": "Mohamed",
    "email": "mohamed.youssfi@example.com",
    "fonction": "Professeur"
  }'
```

**Créer une Conférence:**
```bash
curl -X POST http://localhost:8080/api/commands/conferences/create \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "titre": "Microservices avec Spring Cloud",
    "type": "ACADEMIQUE",
    "date": "2025-01-15T10:00:00",
    "duree": 120,
    "nombreInscrits": 0
  }'
```

**Ajouter une Review:**
```bash
curl -X POST http://localhost:8080/api/commands/conferences/{conferenceId}/reviews \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "texte": "Excellente conférence, très instructive!",
    "note": 5
  }'
```

---

## Sécurité (perspective)

### Authentification OAuth2 avec Keycloak

L'application utilise Keycloak comme serveur d'autorisation OAuth2/OIDC.

#### Configuration de Keycloak

1. Accéder à Keycloak: `http://localhost:8080`
2. Credentials par défaut: `admin/admin`
3. Créer un realm: `conference-realm`
4. Créer un client: `conference-client`
5. Configurer les rôles:
   - `ROLE_ADMIN`: Accès complet
   - `ROLE_USER`: Accès lecture seule
   - `ROLE_SPEAKER`: Gestion des keynotes

#### Obtenir un token JWT

```bash
curl -X POST http://localhost:8080/realms/conference-realm/protocol/openid-connect/token \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "client_id=conference-client" \
  -d "client_secret={secret}" \
  -d "username={username}" \
  -d "password={password}" \
  -d "grant_type=password"
```

#### Utiliser le token dans les requêtes

```bash
curl -X GET http://localhost:8080/api/queries/conferences \
  -H "Authorization: Bearer {access_token}"
```

---

## Docker Compose

Le fichier `docker-compose.yml` configure tous les services d'infrastructure:

```yaml
version: '3.8'
services:
  # AXON Server
  axon-server:
    image: axoniq/axonserver:latest
    ports:
      - "8024:8024"
      - "8124:8124"
    
  # MySQL
  mysql:
    image: mysql:8.0
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: conference_db
    ports:
      - "3306:3306"
  
  # Zookeeper & Kafka
  zookeeper:
    image: confluentinc/cp-zookeeper:latest
    ports:
      - "2181:2181"
  
  kafka:
    image: confluentinc/cp-kafka:latest
    ports:
      - "9092:9092"
    depends_on:
      - zookeeper
  
  # Keycloak
  keycloak:
    image: quay.io/keycloak/keycloak:latest
    environment:
      KEYCLOAK_ADMIN: admin
      KEYCLOAK_ADMIN_PASSWORD: admin
    ports:
      - "8180:8080"
    command: start-dev
```

## Ordre de Démarrage

1. **Infrastructure** (Docker Compose)
   - MySQL databases
   - Axon Server
   - Kafka & Zookeeper

2. **Services Techniques**
   - Discovery Service 
   - Config Service
   - Gateway Service

3. **Services Métier**
   - Command Services 
   - Query Services 

## Communication

- **Synchronisation**: Kafka pour la communication asynchrone entre services
- **Event Store**: Axon Server pour le stockage des événements
- **Service Discovery**: Eureka pour la découverte des services
- **Configuration**: Config Service pour la configuration centralisée

## Bases de données

- **Event Store**: Axon Server (stockage des événements)
- **Read Models**: MySQL (une base par service pour les projections)

---


##  Fonctionnalités Réalisées

 1. Architecture technique du projet  
 2. Diagramme de classe global  
 3. Déploiement du serveur AXON Server  
 4. Développement du micro-service Keynote-Service (Command + Query)  
 5. Développement du micro-service Conference-Service (Command + Query)  
 6. Services techniques (Gateway, Eureka, Config Service)  
 7. Analytics en temps réel avec Kafka Streams  
 8. Sécurité avec OAuth2/Keycloak ou JWT  (juste des premiers pas)
 9. Frontend Angular/React  (non implemente)
 10. Script docker-compose.yml  

---

## Contributeurs

- **Noussair Fannan** - Développeur principal
- **Pr. YOUSSFI** - Superviseur académique

---

Ce projet est une démonstration académique illustrant les concepts d'Event Sourcing, CQRS et d'architecture microservices avec Spring Cloud.
