# Atelier gRPC - MicroServices

Application de microservices utilisant gRPC pour la communication entre services.

## Architecture

L'application est composée de 3 modules :

1. **proto** : Définition des contrats gRPC avec Protocol Buffers
2. **mediaserver** : Serveur gRPC implémentant les services
3. **mediaclient** : Client REST consommant les services gRPC

## Structure du Projet

```
mediaappgrpc/
├── proto/                          # Module de définition des contrats
│   ├── src/main/resources/
│   │   └── schema.proto           # Définitions Protocol Buffers
│   └── pom.xml
├── mediaserver/                    # Module serveur gRPC
│   ├── src/main/java/org/example/mediaserver/
│   │   ├── dao/                   # Couche d'accès aux données
│   │   ├── entity/                # Entités métier
│   │   ├── mapper/                # Mappers de conversion
│   │   ├── service/               # Services gRPC
│   │   └── MediaServerApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
├── mediaclient/                    # Module client REST
│   ├── src/main/java/org/example/mediaclient/
│   │   ├── controller/            # Contrôleurs REST
│   │   ├── dto/                   # DTOs
│   │   ├── mapper/                # Mappers de conversion
│   │   ├── service/               # Clients gRPC
│   │   └── MediaClientApplication.java
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
└── pom.xml                         # POM parent

```

## Technologies Utilisées

- **Java 17**
- **Spring Boot 3.1.5**
- **gRPC 1.50.2**
- **Protocol Buffers 3.21.7**
- **Maven**
- **Lombok**
- **ModelMapper**

## Installation et Compilation

### 1. Compiler le module proto

```bash
cd proto
mvn clean install
```

Cela génère les classes Java à partir des fichiers `.proto`.

### 2. Compiler le module mediaserver

```bash
cd ../mediaserver
mvn clean install
```

### 3. Compiler le module mediaclient

```bash
cd ../mediaclient
mvn clean install
```

## Exécution

### 1. Démarrer le serveur gRPC (mediaserver)

```bash
cd mediaserver
mvn spring-boot:run
```

Le serveur gRPC démarre sur le port **9090**.

### 2. Démarrer le client REST (mediaclient)

Dans un autre terminal :

```bash
cd mediaclient
mvn spring-boot:run
```

Le serveur REST démarre sur le port **8081**.

## Endpoints REST Disponibles

### Videos

- **POST** `/api/videos/upload` - Uploader une vidéo
  ```json
  {
    "title": "Ma vidéo",
    "description": "Description de ma vidéo",
    "url": "https://example.com/video",
    "durationSeconds": 300,
    "creator": {
      "id": "2",
      "name": "Xproce",
      "email": "hirchoua.badr@gmail.com"
    }
  }
  ```

- **GET** `/api/videos/test` - Test d'upload avec des données prédéfinies

- **GET** `/api/videos/{id}` - Récupérer une vidéo par son ID

### Creators

- **GET** `/api/creators/{id}` - Récupérer un créateur par son ID

- **GET** `/api/creators/{id}/videos` - Récupérer toutes les vidéos d'un créateur

## Tests de l'API

### Tests avec Postman

Une collection Postman complète est fournie avec **11 requêtes** prêtes à l'emploi et des **tests automatiques**.

#### Installation Rapide

1. **Ouvrir Postman**

2. **Importer la Collection et l'Environnement**
    - Cliquez sur **Import**
    - Glissez-déposez les 2 fichiers suivants :
        - `MediaApp-gRPC-Collection.postman_collection.json`
        - `MediaApp-gRPC-Environment.postman_environment.json`
    - Cliquez sur **Import**

3. **Activer l'Environnement**
    - Sélectionnez **"MediaApp gRPC - Local Environment"**

#### Utilisation

**Test:**
1. Ouvrez la collection **"MediaApp gRPC - API Collection"**
2. Dossier **"Videos"** → **"Test Upload Video (GET)"**
3. Cliquez sur **"Send"**
4. Vous devriez voir une réponse JSON avec une vidéo !

**Structure de la Collection :**

📹 **Videos (6 requêtes)**
- `Test Upload Video (GET)` - Upload rapide avec données prédéfinies
- `Upload Video (POST)` - Upload personnalisé
- `Upload Video - Spring Boot Tutorial` - Exemple #2
- `Upload Video - Microservices Architecture` - Exemple #3
- `Get Video by ID` - Récupération automatique (utilise l'ID sauvegardé)
- `Get Video by ID - Manual` - Récupération manuelle

👤 **Creators (4 requêtes)**
- `Get Creator by ID` - Récupérer Xproce (ID: 2)
- `Get Creator by ID - Creator 1` - Récupérer John Doe (ID: 1)
- `Get Creator Videos` - Toutes les vidéos de Xproce
- `Get Creator 1 Videos` - Toutes les vidéos de John Doe

❤️ **Health Check (1 requête)**
- `Ping Server` - Vérifier que le serveur répond

#### Fonctionnalités Avancées

✅ **Tests Automatiques**
- Chaque requête vérifie automatiquement le status code, la structure et les valeurs
- Consultez l'onglet **"Test Results"** après chaque requête

💾 **Variables Dynamiques**
- Les IDs des vidéos créées sont sauvegardés automatiquement
- Réutilisation automatique dans les requêtes suivantes
- Aucun copier-coller nécessaire !

🏃 **Runner Compatible**
- Exécutez **toutes les requêtes automatiquement** :
    1. Cliquez sur les **3 points** (•••) à côté de la collection
    2. Sélectionnez **"Run collection"**
    3. Cliquez sur **"Run MediaApp gRPC - API Collection"**
    4. Consultez le rapport complet avec tous les résultats !

#### Ordre d'Exécution Recommandé

Pour un test complet, exécutez dans cet ordre :

1. **Health Check** → `Ping Server`
2. **Videos** → `Test Upload Video (GET)`
3. **Videos** → `Upload Video (POST)`
4. **Videos** → `Get Video by ID`
5. **Creators** → `Get Creator by ID`
6. **Creators** → `Get Creator Videos`

---

## Auteur

MIAHI Othmane
- Email: miahi.othmane@ensam-casa.ma
- GitHub: https://github.com/Miahi21/