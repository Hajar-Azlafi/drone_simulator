# 📋 Simulateur de Flotte de Drones - Documentation Complète

## 📌 Informations Générales du Projet

**Nom du projet:** Drone Simulator  
**Version:** 1.0.0  
**Groupe Maven:** com.drone  
**Artefact ID:** drone-simulator  
**Type de packaging:** JAR exécutable (Spring Boot)  
**Auteur/Contexte:** Projet M1 RSI - 2025/2026 | Professeur A. Marzouk  
**Langue:** Java 17+, React 18+  
**Encoding:** UTF-8  

---

## 📝 Description du Projet

Le **Drone Simulator** est une application de simulation de déplacements de drones sur une carte rectangulaire avec obstacles. 

### Objectifs Principaux:

1. **Démontrer la programmation orientée objet** - Utilisation complète des concepts OOP (héritage, encapsulation, polymorphisme)
2. **Implémenter le traitement séquentiel** - Mode basique exécutant les drones l'un après l'autre
3. **Implémenter la programmation concurrente** - Mode utilisant les threads Java (ReentrantLock, Condition, CountDownLatch)
4. **Démontrer la communication réseau** - Mode client/serveur utilisant TCP/IP
5. **Créer une API REST moderne** - Intégration Spring Boot avec endpoints JSON
6. **Fournir une interface utilisateur web** - Frontend React/Vite pour visualiser les simulations

### Points clés du projet:

- ✅ **3 versions du simulateur** accessibles via un menu interactif
- ✅ **4 modes d'exécution** (Basique, Concurrent, Serveur, Client)
- ✅ **Gestion des obstacles dynamiques** générés aléatoirement
- ✅ **Support des drones illimités** (multithread-safe)
- ✅ **API REST complète** avec Spring Boot
- ✅ **Interface web réactive** avec React et Vite
- ✅ **Synchronisation thread-safe** avec locks et conditions
- ✅ **Format d'entrée de configuration flexible** (fichier drones.txt)

---

## 🛠️ Technologies Utilisées

### Backend (Java)

| Technologie | Version | Description |
|------------|---------|-------------|
| **Java** | 17+ (LTS) | Langage de programmation principal |
| **Spring Boot** | 3.2.0 | Framework web et d'injection de dépendances |
| **Spring Web** | 3.2.0 | Module REST et filtres HTTP |
| **Maven** | 3.6+ | Gestionnaire de build et dépendances |
| **Threads Java** | 17 | Concurrence avec ReentrantLock, Condition, CountDownLatch |
| **Java NIO/Sockets** | 17 | Communication réseau TCP/IP |

### Frontend (Web UI)

| Technologie | Version | Description |
|------------|---------|-------------|
| **React** | 18.3.1 | Bibliothèque UI moderne |
| **React-DOM** | 18.3.1 | Intégration React au DOM |
| **Vite** | 5.4.10 | Bundler et serveur dev ultra-rapide |
| **Vite React Plugin** | 4.3.1 | Support JSX et hot reload |
| **CSS3** | Native | Styling des composants |
| **JavaScript (ES6+)** | ES2022+ | Langage de script du frontend |

### Outils et Build

| Outil | Version | Description |
|------|---------|-------------|
| **Maven Plugin (Spring Boot)** | Latest | Création du JAR exécutable |
| **Maven Compiler** | 3.8+ | Compilation avec Java 17 |
| **Maven Clean Plugin** | Latest | Nettoyage du répertoire build |
| **Maven Jar Plugin** | Latest | Création des artifacts JAR |

---

## 📁 Structure Intégrale du Projet

```
drone-simulator/
├── 📄 pom.xml                          # Fichier de configuration Maven
├── 📄 README.md                        # Documentation initiale
├── 📄 DETAILED_README.md               # Cette documentation (très détaillée)
├── 📄 drones.txt                       # Fichier de configuration des drones
├── 📄 sources.txt                      # Fichier de sources (si applicable)
│
├── 📂 src/
│   ├── 📂 main/
│   │   ├── 📂 java/
│   │   │   └── 📂 com/drone/simulator/
│   │   │       ├── 📄 Application.java          # Point d'entrée Spring Boot
│   │   │       ├── 📄 Main.java                 # Point d'entrée menu interactif
│   │   │       │
│   │   │       ├── 📂 api/                      # Module API REST
│   │   │       │   ├── 📂 config/
│   │   │       │   │   └── 📄 CorsConfig.java  # Configuration CORS pour React
│   │   │       │   ├── 📂 controller/
│   │   │       │   │   └── 📄 SimulatorController.java  # REST endpoints
│   │   │       │   ├── 📂 dto/
│   │   │       │   │   ├── 📄 DroneRequest.java         # DTO pour requête drone
│   │   │       │   │   ├── 📄 SimulationRequest.java    # DTO pour requête simulation
│   │   │       │   │   └── 📄 SimulationResponse.java   # DTO pour réponse simulation
│   │   │       │   └── 📂 service/
│   │   │       │       └── 📄 SimulationService.java    # Logique métier simulation
│   │   │       │
│   │   │       ├── 📂 model/                    # Classes métier
│   │   │       │   ├── 📄 Drone.java            # Classe représentant un drone
│   │   │       │   └── 📄 SimulatorMap.java     # Classe représentant la carte
│   │   │       │
│   │   │       ├── 📂 basic/                    # Mode 1: Simulateur basique
│   │   │       │   └── 📄 BasicSimulator.java   # Exécution séquentielle
│   │   │       │
│   │   │       ├── 📂 concurrent/               # Mode 2: Simulateur concurrent
│   │   │       │   ├── 📄 ConcurrentSimulator.java  # Orchestration multithread
│   │   │       │   ├── 📄 DroneWorker.java          # Thread pour chaque drone
│   │   │       │   └── 📄 DisplayWorker.java        # Thread d'affichage (GUI)
│   │   │       │
│   │   │       ├── 📂 network/                  # Mode 3 & 4: Réseau TCP/IP
│   │   │       │   ├── 📄 DroneServer.java      # Serveur TCP (mode 3)
│   │   │       │   ├── 📄 DroneClient.java      # Client TCP (mode 4)
│   │   │       │   └── 📄 ServerConnectionHandler.java  # Gestionnaire client serveur
│   │   │       │
│   │   │       └── 📂 utils/                    # Classes utilitaires
│   │   │           └── 📄 FileConfigReader.java # Lecteur fichier configuration
│   │   │
│   │   └── 📂 resources/                        # Ressources (config Spring)
│   │
│   └── 📂 test/                                  # Tests unitaires (optionnel)
│
├── 📂 target/                          # Répertoire de build (généré)
│   ├── 📦 drone-simulator-1.0.0.jar.original
│   ├── 📂 classes/                     # Classes compilées
│   │   └── 📂 com/drone/simulator/
│   │       ├── api/
│   │       ├── basic/
│   │       ├── concurrent/
│   │       ├── model/
│   │       ├── network/
│   │       └── utils/
│   ├── 📂 generated-sources/
│   ├── 📂 maven-archiver/
│   └── 📂 maven-status/
│
└── 📂 web-ui/                          # Interface React/Vite
    ├── 📄 package.json                 # Dépendances npm et scripts
    ├── 📄 vite.config.js               # Configuration Vite
    ├── 📄 index.html                   # HTML principal
    ├── 📄 README.md                    # Docs spécifiques UI
    ├── 📄 styles.css                   # Styles CSS globaux
    ├── 📂 src/
    │   ├── 📄 App.jsx                  # Composant principal
    │   ├── 📄 main.jsx                 # Point d'entrée React
    │   └── 📄 styles.css               # Styles des composants
    └── 📂 node_modules/                # Dépendances npm (généré)

```

---

## 📚 Description Détaillée des Composants

### Backend - Architecture

#### 1. **Point d'Entrée (Main.java)**

```java
- Classe: com.drone.simulator.Main
- Rôle: Menu interactif principal
- Fonctionnalités:
  • Affichage du menu de sélection
  • Gestion des 5 options (Basique, Concurrent, Serveur, Client, Quitter)
  • Support UTF-8 pour affichage français
  • Boucle interactive continue
- Interaction: Lecture Scanner depuis stdin
```

#### 2. **Classe Métier: Drone (model/Drone.java)**

```java
Attributs:
  - int id                      # Identifiant unique (ex: 0, 1, 2...)
  - int x                       # Coordonnée X (colonne)
  - int y                       # Coordonnée Y (ligne)
  - char orientation            # N (Nord), S (Sud), E (Est), W (Ouest)
  - String commands             # Chaîne de commandes (ex: "LMLMLMLMM")

Méthodes principales:
  - void turnLeft()             # Rotation 90° gauche (N→W→S→E→N)
  - void turnRight()            # Rotation 90° droite (N→E→S→W→N)
  - void moveForward()          # Déplacement avant
  - void moveBackward()         # Déplacement arrière
  - void executeCommand(char)   # Exécute une commande (L/R/M/B)
  - void executeAllCommands()   # Exécute toutes les commandes
  - String getStatus()          # Retourne "x y orientation"
  - Getter/Setter              # Accès aux propriétés
```

#### 3. **Classe Métier: SimulatorMap (model/SimulatorMap.java)**

```java
Attributs:
  - int width                   # Largeur de la carte
  - int height                  # Hauteur de la carte
  - boolean[][] obstacles      # Matrice des obstacles
  - List<Drone> drones         # Liste des drones présents

Méthodes principales:
  - void generateObstacles(List<Drone>)  # Génère obstacles aléatoires
  - void placeDrones(List<Drone>)        # Place les drones sur la carte
  - boolean isBlocked(int x, int y)      # Vérifie collision obstacle
  - boolean isDroneAt(int x, int y)      # Vérifie présence drone
  - String displayMap()                  # Retourne la carte en String
  - void updateDisplay()                 # Rafraîchit l'affichage console
```

#### 4. **Mode 1: BasicSimulator (basic/BasicSimulator.java)**

```
Architecture: Simulateur séquentiel simple

Flux d'exécution:
  1. Chargement configuration depuis drones.txt
  2. Création SimulatorMap
  3. Génération obstacles aléatoires
  4. Boucle pour chaque drone:
     a. Affichage position initiale
     b. Exécution commandes une par une
     c. Affichage position après chaque commande
     d. Délai 200ms entre commandes (paramètre COMMAND_DELAY)
  5. Affichage positions finales

Output formaté:
  "Résultats du Simulateur Basique"
  "================================"
  [Affichage séquentiel de chaque drone]
  "Positions finales des drones:"
  [Liste finale]

Caractéristiques:
  - Exécution: Séquentielle (un drone à la fois)
  - Affichage: Mise à jour console en temps réel
  - Synchronisation: Aucune (pas de multithread)
  - Délai: 200ms entre chaque commande
```

#### 5. **Mode 2: ConcurrentSimulator (concurrent/)**

```
Architecture: Simulateur multithread avec synchronisation

Composants:
  - ConcurrentSimulator.java: Orchestrateur principal
  - DroneWorker.java: Thread pour l'exécution de chaque drone
  - DisplayWorker.java: Thread dédié pour mise à jour affichage

Synchronisation:
  - ReentrantLock displayLock         # Lock pour accès critique
  - Condition displayCondition        # Signal pour coordination threads
  - CountDownLatch latch              # Attente fin de tous drones

Flux d'exécution:
  1. Chargement configuration
  2. Création de (N+1) threads:
     - 1 thread DisplayWorker (rafraîchit toutes les 100ms)
     - N threads DroneWorker (un par drone)
  3. Synchronisation avec CountDownLatch
  4. Attente fin tous threads
  5. Affichage résultats

Sections critiques:
  - Accès map.drones[]
  - Mise à jour position drone
  - Affichage console

Thread-Safety:
  - Actions atomiques sur les drones
  - Synchronisation avant affichage
  - Condition signalée après chaque action
```

#### 6. **Mode 3 & 4: Network (network/)**

```
Composants:

A. DroneServer.java (Mode Serveur):
  - Classe: com.drone.simulator.network.DroneServer
  - Port: 5000 (constante PORT)
  - Flux:
    1. Création ServerSocket(5000)
    2. Boucle infinie d'écoute
    3. Accepte connexions clients
    4. Crée nouveau thread pour chaque client
    5. Transmet à ServerConnectionHandler

B. DroneClient.java (Mode Client):
  - Classe: com.drone.simulator.network.DroneClient
  - Connexion: localhost:5000
  - Flux:
    1. Connexion au serveur
    2. Envoie fichier drones.txt
    3. Reçoit et affiche résultats
    4. Ferme connexion

C. ServerConnectionHandler.java:
  - Traitement par thread du client
  - Lecture configuration reçue
  - Exécution simulation
  - Envoi résultats

Protocole TCP:
  - Format: Texte simple (UTF-8)
  - Message: Configuration suivie de resultats
  - Fermeture: Gracieuse après transmission
```

#### 7. **API REST (api/)**

```
Controller: SimulatorController
URL de base: http://localhost:8080/api

Endpoints:

POST /api/simulate
├── Content-Type: application/json
├── Body (SimulationRequest):
│   ├── int width              # Largeur carte
│   ├── int height             # Hauteur carte
│   ├── List<DroneRequest> drones
│   │   ├── int id
│   │   ├── int x
│   │   ├── int y
│   │   ├── char orientation
│   │   └── String commands
│   └── String mode            # "basic" ou "concurrent"
├── Réponse (SimulationResponse):
│   ├── boolean success
│   ├── String message
│   ├── List<String> frames    # Snapshots de carte
│   ├── List<String> finalPositions
│   └── long executionTimeMs   # Durée en ms
└── HTTP 200 OK si succès

GET /api/health
├── Réponse: {"status":"ok"}
└── HTTP 200 OK
```

Configuration CORS (CorsConfig.java):
```
- Accepte requêtes depuis React UI
- Enable credentials: true
- Allow: GET, POST, OPTIONS
- Headers: Content-Type, Authorization
```

#### 8. **Utilitaires (utils/)**

```
FileConfigReader.java:
  - Méthode: static readDrones(String filename)
  - Entrée: Fichier drones.txt
  - Format attendu:
    largeur hauteur
    [nombre de drones]
    x1 y1 orientation1 commands1
    x2 y2 orientation2 commands2
    ...
  - Retour: List<Drone>
  - Exceptions: IOException si fichier inexistant
```

### Frontend - Architecture React/Vite

#### Structure web-ui/

```
web-ui/
├── package.json
│   ├── name: "drone-simulator-web-ui"
│   ├── version: "1.0.0"
│   ├── scripts:
│   │   ├── dev: "vite"              # Démarrage serveur dev (http://localhost:5174)
│   │   ├── build: "vite build"      # Build production
│   │   └── preview: "vite preview"  # Prévisualisation build
│   └── dependencies:
│       ├── react@18.3.1
│       └── react-dom@18.3.1
│
├── vite.config.js
│   ├── Port: 5174 par défaut
│   ├── Proxy: http://localhost:8080 pour /api
│   └── Plugin React JSX
│
├── index.html
│   ├── Point d'entrée HTML
│   ├── Balise root: <div id="root"></div>
│   └── Script: main.jsx
│
├── src/
│   ├── App.jsx              # Composant principal React
│   │   ├── State management
│   │   ├── Formulaire entrée
│   │   ├── Appel API /api/simulate
│   │   └── Affichage résultats
│   │
│   ├── main.jsx             # Point d'entrée React
│   │   ├── ReactDOM.createRoot('#root')
│   │   └── Rendu App.jsx
│   │
│   └── styles.css           # Styles globaux
│       ├── Layout
│       ├── Formulaires
│       ├── Affichage simulation
│       └── Responsive design
│
└── node_modules/            # Dépendances npm (non versionné)
    ├── react/
    ├── react-dom/
    ├── vite/
    └── @vitejs/

```

---

## 📦 Dépendances Complètes

### Backend (Maven)

```xml
<!-- Spring Boot Parent POM -->
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>3.2.0</version>
</parent>

<!-- Spring Boot Web (REST + Tomcat) -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-web</artifactId>
  <!-- Inclut:
    - Spring Core, Context, AOP
    - Spring Web MVC
    - Apache Tomcat
    - JSON (Jackson)
    - Logging (SLF4J)
  -->
</dependency>

<!-- Build Plugins -->
<plugin>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-maven-plugin</artifactId>
  <!-- Crée un JAR exécutable avec embedded Tomcat -->
</plugin>
```

### Frontend (npm/Node.js)

```json
{
  "dependencies": {
    "react": "^18.3.1",        // Core React library
    "react-dom": "^18.3.1"      // React rendering for browsers
  },
  "devDependencies": {
    "vite": "^5.4.10",          // Modern bundler
    "@vitejs/plugin-react": "^4.3.1"  // React JSX support for Vite
  }
}
```

---

## ⚙️ Configuration et Installation

### Prérequis

#### Système
```
OS: Windows, Linux, macOS
RAM: Minimum 2GB (4GB recommandé)
Disque: Minimum 2GB (pour Maven cache + node_modules)
```

#### Logiciels Requis

```
Java Development Kit (JDK):
  - Version: 17+ (LTS)
  - Installer: https://www.oracle.com/java/technologies/downloads/
  - Vérification: java -version

Maven:
  - Version: 3.6+ (de préférence 3.9+)
  - Installer: https://maven.apache.org/download.cgi
  - Vérification: mvn -version
  - Ou: Utiliser Maven Wrapper (mvn.cmd inclus)

Node.js:
  - Version: 14+ (de préférence 18+ LTS)
  - Installer: https://nodejs.org/
  - Vérification: node -v && npm -v

Git (optionnel):
  - Pour cloner le repo
```

### Installation Détaillée

#### Étape 1: Récupérer le projet

```bash
# Option A: Si vous avez Git
git clone <repository-url>
cd drone-simulator

# Option B: Extraire l'archive ZIP
unzip drone-simulator.zip
cd drone-simulator
```

#### Étape 2: Compiler le Backend

```bash
# Se placer à la racine du projet
cd c:\Users\poste\Desktop\drone-simulator\drone-simulator

# Build Maven (télécharge dépendances, compile, package)
mvn clean package

# Ou avec Maven Wrapper (s'il existe)
./mvnw clean package

# Résultat: target/drone-simulator-1.0.0.jar
```

**Temps de build estimé:** 2-5 minutes (sur première exécution avec téléchargement dépendances)

#### Étape 3: Configuration des Drones

Créer ou éditer `drones.txt` à la racine du projet:

```
20 20
0 5 N LMLMLMLMM
5 0 S MMRMMRMRRM
```

Ligne 1: `largeur hauteur` (carte)
Ligne 2+: `x y orientation commandes` (drones)

#### Étape 4: Installer Frontend

```bash
cd web-ui

# Installer les dépendances npm
npm install

# Vérification: devrait créer node_modules/
ls -la node_modules/
```

---

## 🚀 Modes d'Exécution

### Mode 1: Simulateur Basique (Séquentiel)

```bash
# Compiler d'abord
mvn clean package

# Lancer (depuis répertoire contenant drones.txt)
java -jar target/drone-simulator-1.0.0.jar

# Choisir: 1
# Menu affichera:
==================================================
       SIMULATEUR DE FLOTTE DE DRONES
==================================================
  1. Mode Basique   (séquentiel)
  2. Mode Concurrent (multithread)
  3. Mode Serveur   (TCP port 5000)
  4. Mode Client    (connexion serveur)
  5. Quitter
==================================================
Choix : 1
```

**Output attendu:**
```
Résultats du Simulateur Basique
================================

Initialisation de la carte (20x20)...

Drone 0 : Position initiale : 0 5 N | Commandes : LMLMLMLMM
===========================================
[Affichage de la carte]
Position du drone 0 : 1 5 N
Position du drone 0 : 1 6 N
...
Positions finales des drones:
Drone 0 : 1 3 S
Drone 1 : 5 1 E
```

### Mode 2: Simulateur Concurrent (Multithread)

```bash
java -jar target/drone-simulator-1.0.0.jar

# Choisir: 2

# Output:
==================================================
     MODE CONCURRENT - Simulation Multithread
==================================================
[Rafraîchissement toutes les 100ms]
[Affichage temps réel de tous les drones]
```

**Caractéristiques:**
- Tous les drones se déplacent simultanément
- Mise à jour graphique toutes les 100ms
- Thread-safe avec ReentrantLock

### Mode 3: Mode Serveur TCP

```bash
# Terminal 1: Démarrer le serveur
java -jar target/drone-simulator-1.0.0.jar

# Choisir: 3
==================================================
     MODE SERVEUR - En attente de connexions
==================================================
[SERVEUR] Démarrage sur le port 5000...
[SERVEUR] En attente de connexion client...
```

### Mode 4: Mode Client TCP

```bash
# Terminal 2 (après serveur lancé): Démarrer le client
java -jar target/drone-simulator-1.0.0.jar

# Choisir: 4
[CLIENT] Connexion au serveur localhost:5000...
[CLIENT] Configuration envoyée
[CLIENT] Résultats reçus:
[Affichage résultats]
```

### Mode 5: API REST + Web UI

```bash
# Terminal 1: Démarrer le serveur Spring Boot
java -jar target/drone-simulator-1.0.0.jar

# (Menu ne s'affiche PAS automatiquement avec Spring Boot)
# À la place, l'API est accessible sur http://localhost:8080

# Terminal 2: Démarrer le frontend React
cd web-ui
npm run dev

# Output:
  VITE v5.4.10  ready in 245 ms

  ➜  Local:   http://localhost:5174/
  ➜  press h to show help
```

Ouvrir navigateur: http://localhost:5174

---

## 📄 Format de Configuration: drones.txt

### Spécification

```
Ligne 1: <largeur> <hauteur>
Ligne 2: <nombre de drones>
Ligne 3+: <x> <y> <orientation> <commandes>
```

### Paramètres

**Largeur / Hauteur:**
- Type: Entier positif
- Exemple: 20 20 = carte 20x20 (400 cases)
- Limite: Généralement < 100 pour affichage console

**Position X, Y:**
- Type: Entier >= 0
- X: Colonne (0 à largeur-1)
- Y: Ligne (0 à hauteur-1)
- Exemple: 0 5 = coin gauche, ligne 5

**Orientation:**
- Valeurs: N | S | E | W
- N = Nord (haut)
- S = Sud (bas)
- E = Est (droite)
- W = Ouest (gauche)

**Commandes:**
- L = Rotation gauche 90° (N→W, W→S, S→E, E→N)
- R = Rotation droite 90° (N→E, E→S, S→W, W→N)
- M = Avancer d'une case dans la direction courante
- B = Reculer d'une case (selon direction courante)
- Exemple: "LMLMLMLMM" = déplacement complexe

### Exemple Complet

```
20 20
2
0 5 N LMLMLMLMM
5 0 S MMRMMRMRRM
```

**Explication:**
- Carte: 20x20
- 2 drones
- Drone 0: Position initiale (0,5), orientation Nord, exécute LMLMLMLMM
- Drone 1: Position initiale (5,0), orientation Sud, exécute MMRMMRMRRM

---

## 🔌 API REST Documentation

### Endpoints

#### POST /api/simulate

**URL:** `http://localhost:8080/api/simulate`

**Requête JSON:**
```json
{
  "width": 20,
  "height": 20,
  "drones": [
    {
      "id": 0,
      "x": 0,
      "y": 5,
      "orientation": "N",
      "commands": "LMLMLMLMM"
    },
    {
      "id": 1,
      "x": 5,
      "y": 0,
      "orientation": "S",
      "commands": "MMRMMRMRRM"
    }
  ],
  "mode": "basic"
}
```

**Réponse JSON (200 OK):**
```json
{
  "success": true,
  "message": "Simulation exécutée avec succès",
  "frames": [
    "^....#....#...#.....",
    "v....#....#...#.....",
    ">....................",
    "<.....................",
    "......................"
  ],
  "finalPositions": [
    "Drone 0: 1 3 S",
    "Drone 1: 5 1 E"
  ],
  "executionTimeMs": 145
}
```

**Codes HTTP:**
- `200 OK`: Simulation réussie
- `400 Bad Request`: Format requête invalide
- `500 Internal Server Error`: Erreur execution

#### GET /api/health

**URL:** `http://localhost:8080/api/health`

**Réponse JSON (200 OK):**
```json
{
  "status": "ok"
}
```

### Exemple d'appel (cURL)

```bash
curl -X POST http://localhost:8080/api/simulate \
  -H "Content-Type: application/json" \
  -d '{
    "width": 20,
    "height": 20,
    "drones": [
      {"id": 0, "x": 0, "y": 5, "orientation": "N", "commands": "LMLMLMLMM"}
    ],
    "mode": "basic"
  }'
```

### Exemple d'appel (JavaScript/Fetch)

```javascript
const response = await fetch('http://localhost:8080/api/simulate', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json'
  },
  body: JSON.stringify({
    width: 20,
    height: 20,
    drones: [
      {
        id: 0,
        x: 0,
        y: 5,
        orientation: 'N',
        commands: 'LMLMLMLMM'
      }
    ],
    mode: 'basic'
  })
});

const data = await response.json();
console.log(data);
```

---

## 🎨 Interface Web (React)

### Architecture React

**App.jsx** (Composant Principal):

```javascript
Fonctionnalités:
- Formulaire entrée configuration
  • Largeur/Hauteur de la carte
  • Liste dynamique des drones
  • Mode simulateur (basic/concurrent)
  
- Bouton "Lancer Simulation"
  • Appel POST /api/simulate
  • Gestion erreurs
  • Affichage chargement
  
- Affichage Résultats
  • Grille de la carte avec obstacles
  • Positions finales des drones
  • Temps d'exécution
  • Frames animées (optionnel)

- Styling:
  • Responsive design (mobile-friendly)
  • CSS Grid pour la carte
  • Couleurs et animations
```

### Démarrage Frontend

```bash
# Terminal depuis web-ui/
npm run dev

# Output:
  VITE v5.4.10  ready in 234 ms

  ➜  Local:   http://localhost:5174/
  ➜  press h to show help

# Ouvrir navigateur à http://localhost:5174
```

### Build Production

```bash
# Depuis web-ui/
npm run build

# Génère:
# dist/
#   ├── index.html
#   ├── assets/
#   │   ├── main-xxxxx.js
#   │   └── main-xxxxx.css
```

---

## 🏗️ Architecture Globale du Système

```
┌─────────────────────────────────────────────────────────────────┐
│                     ARCHITECTURE COMPLÈTE                       │
└─────────────────────────────────────────────────────────────────┘

┌─────────────────────┐
│    WEB BROWSER      │ localhost:5174
│  ┌───────────────┐  │
│  │  React UI     │  │ ◄─── npm run dev
│  │  (App.jsx)    │  │
│  └───────────────┘  │
└──────────┬──────────┘
           │ HTTP REST (JSON)
           ▼
┌─────────────────────────────────────────────────────────────────┐
│              SPRING BOOT APPLICATION                            │
│              localhost:8080                                     │
│                                                                 │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │ SimulatorController                                      │  │
│  │  POST /api/simulate                                      │  │
│  │  GET  /api/health                                        │  │
│  └──────────────────────────────────────────────────────────┘  │
│                     ▲                                           │
│                     │                                           │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │ SimulationService                                        │  │
│  │  - Orchestration simulation                             │  │
│  │  - Appel BasicSimulator ou ConcurrentSimulator          │  │
│  └──────────────────────────────────────────────────────────┘  │
│           │              │                    │                 │
│           ▼              ▼                    ▼                 │
│  ┌──────────────┐ ┌──────────────┐ ┌───────────────────────┐  │
│  │BasicSimulator│ │ConcurrentSim │ │ DroneServer/Client    │  │
│  │  Sequential  │ │  Multithread │ │  Network TCP/IP       │  │
│  └──────────────┘ └──────────────┘ └───────────────────────┘  │
│           │              │                    │                 │
│           └──────────────┴────────────────────┘                 │
│                     ▲                                           │
│                     │                                           │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │ SimulatorMap & Drone (Model)                             │  │
│  │  - Carte avec obstacles                                  │  │
│  │  - État drones                                           │  │
│  │  - Logique mouvement                                     │  │
│  └──────────────────────────────────────────────────────────┘  │
│                     ▲                                           │
│                     │                                           │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │ FileConfigReader (Utils)                                 │  │
│  │  - Lecture drones.txt                                    │  │
│  └──────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
           ▲
           │ Fichier (drones.txt)
           │
        drones.txt
        (Configuration)
```

---

## 🔀 Flux d'Exécution par Mode

### Mode Basique (Séquentiel)

```
Main.java (Menu)
    │
    ├─► Choix: 1
    │
    ▼
BasicSimulator.run()
    │
    ├─► loadConfiguration(drones.txt)
    │   └─► FileConfigReader.readDrones()
    │       └─► Retour: List<Drone>
    │
    ├─► SimulatorMap.generateObstacles()
    │   └─► Placement aléatoire obstacles
    │
    ├─► Pour chaque Drone:
    │   ├─► Affichage position initiale
    │   ├─► Pour chaque Commande:
    │   │   ├─► drone.executeCommand(cmd)
    │   │   ├─► Affichage nouvelle position
    │   │   └─► Délai 200ms
    │   └─► Tableau affichage
    │
    └─► Affichage positions finales
```

### Mode Concurrent (Multithread)

```
ConcurrentSimulator.run()
    │
    ├─► loadConfiguration(drones.txt)
    │
    ├─► Création ReentrantLock displayLock
    ├─► Création Condition displayCondition
    ├─► Création CountDownLatch(N drones)
    │
    ├─► displayWorker.start()
    │   └─► Rafraîchissement carte toutes les 100ms
    │
    ├─► Pour chaque Drone i:
    │   └─► new DroneWorker(drone_i).start()
    │       └─► Exécute commandes du drone_i
    │
    └─► CountDownLatch.await()  [Blocage jusqu'à fin tous]
        └─► Affichage résultats finaux
```

### Mode Serveur/Client TCP

```
Terminal 1:                    Terminal 2:

Main.java (Menu)               Main.java (Menu)
    │                              │
    ├─► Choix: 3                   ├─► Choix: 4
    │                              │
    ▼                              ▼
DroneServer.start()            DroneClient.run()
    │                              │
    ├─► ServerSocket(5000)         ├─► Socket(localhost:5000)
    │                              │
    ├─► Accept client ◄────────────┤
    │                              │
    ├─► ServerConnectionHandler    ├─► Envoie drones.txt
    │   ├─► Lit config             │
    │   ├─► Exécute simulation     │
    │   └─► Envoie résultats ──────┤
    │                              │
    │                              ├─► Reçoit résultats
    │                              │
    │                              └─► Affiche
    │
    └─► Ferme connexion
```

---

## 🔧 Compilation et Build Détaillé

### Maven Clean Package

```bash
mvn clean package

# Étapes:
# 1. clean
#    └─► Supprime répertoire target/
#
# 2. validate
#    └─► Vérifie pom.xml valide
#
# 3. compile
#    └─► javac compile Java sources
#        ├─► Crée target/classes/
#        └─► Compile: ~25 fichiers .java
#
# 4. test (optionnel - pas de tests ici)
#
# 5. package
#    └─► Crée JAR exécutable
#        ├─► spring-boot-maven-plugin
#        ├─► Embed Tomcat
#        └─► Crée: target/drone-simulator-1.0.0.jar
#
# Fichiers générés:
#   target/
#   ├── classes/                    # Bytecode compilé
#   ├── drone-simulator-1.0.0.jar   # JAR exécutable
#   ├── maven-archiver/
#   ├── maven-status/
#   └── generated-sources/
```

### Artefacts de Build

```
target/drone-simulator-1.0.0.jar
├─ Classes bytecode (.class)
├─ Ressources (application.properties, etc.)
├─ Manifeste (Main-Class: ...)
├─ Tomcat embedded
├─ Spring Boot libraries
└─ Dépendances (Jackson, SLF4J, etc.)

Taille: ~50MB (40MB dépendances)
Exécutable: java -jar target/drone-simulator-1.0.0.jar
```

---

## 📊 Classes et Méthodes Principales

### Drone.java (Complet)

```java
public class Drone {
    private int id;
    private int x, y;
    private char orientation;
    private String commands;
    private static final char[] ROTATION = {'N', 'E', 'S', 'W'};
    
    // Constructeur
    public Drone(int id, int x, int y, char orientation, String commands)
    
    // Rotations
    public void turnLeft()
    public void turnRight()
    
    // Mouvements
    public void moveForward()
    public void moveBackward()
    
    // Exécution
    public void executeCommand(char cmd)  // L, R, M, B
    public void executeAllCommands()
    
    // Accesseurs
    public int getId()
    public int getX()
    public int getY()
    public char getOrientation()
    public String getCommands()
    public String getStatus()
}
```

### SimulatorMap.java (Complet)

```java
public class SimulatorMap {
    private int width, height;
    private boolean[][] obstacles;
    private List<Drone> drones;
    
    // Initialisation
    public SimulatorMap(int width, int height)
    
    // Obstacles
    public void generateObstacles(List<Drone> drones)
    public boolean isBlocked(int x, int y)
    
    // Drones
    public void placeDrones(List<Drone> drones)
    public boolean isDroneAt(int x, int y)
    
    // Affichage
    public String displayMap()
    public void updateDisplay()
    
    // Accesseurs
    public int getWidth()
    public int getHeight()
    public List<Drone> getDrones()
}
```

---

## 🎯 Points Clés d'Apprentissage du Projet

### Concepts OOP

1. **Encapsulation** (Drone, SimulatorMap)
   - Attributs privés
   - Getters/Setters
   - Masquage implémentation

2. **Héritage** (optionnel dans architecture)
   - Pourrait avoir classe abstraite Simulator

3. **Polymorphisme** (Interfaces)
   - BasicSimulator, ConcurrentSimulator ont même interface

### Programmation Concurrente

1. **Threads**
   - Thread.start(), Thread.sleep()
   - Création threads avec Runnable

2. **Synchronisation**
   - ReentrantLock (meilleur que synchronized)
   - Condition pour signalisation
   - CountDownLatch pour barrière

3. **Thread Safety**
   - Sections critiques
   - Accès concurrent à données partagées

### Networking

1. **TCP/IP Sockets**
   - ServerSocket, Socket
   - InputStreamReader, PrintWriter
   - Gestion connexions multiples

### API REST & Spring Boot

1. **REST Principles**
   - HTTP Methods (GET, POST, PUT, DELETE)
   - Status codes (200, 400, 500)
   - Content negotiation (JSON)

2. **Spring Framework**
   - @RestController, @RequestMapping
   - @Autowired Dependency Injection
   - @PostMapping, @GetMapping

3. **CORS Configuration**
   - Cross-Origin Resource Sharing
   - Permettre requêtes depuis React frontend

### Frontend Modern

1. **React**
   - Components (JSX)
   - State management
   - Event handling

2. **Build Tools**
   - Vite (remplaçant Webpack)
   - Hot Module Replacement (HMR)
   - Build optimization

---

## 🐛 Dépannage Courant

### Problème 1: Port déjà utilisé (5000 ou 8080)

```
Erreur: Address already in use
Message complet: bind: Address already in use

Solutions:
1. Tuez le processus existant:
   - Windows: netstat -ano | findstr :5000
             taskkill /PID <PID> /F
   - Linux: lsof -i :5000
           kill -9 <PID>

2. Changez le port dans le code
3. Attendez 1-2 minutes (TIME_WAIT socket)
```

### Problème 2: Fichier drones.txt non trouvé

```
Erreur: FileNotFoundException: drones.txt

Solutions:
1. Créez le fichier drones.txt dans le répertoire courant
2. Vérifiez le chemin: pwd (Linux) ou cd (Windows)
3. Utilisez chemin absolu dans le code
```

### Problème 3: "java: command not found"

```
Erreur: java: command not found

Solutions:
1. Installez JDK 17+
2. Ajoutez JAVA_HOME à PATH
   - Windows: setx JAVA_HOME "C:\Program Files\Java\jdk-17"
   - Linux: export PATH=$PATH:/usr/lib/jvm/java-17/bin

3. Vérifiez: java -version
```

### Problème 4: "mvn: command not found"

```
Erreur: mvn: command not found

Solutions:
1. Installez Maven 3.6+
2. Ajoutez M2_HOME à PATH
3. Utilisez Maven Wrapper (si présent): ./mvnw clean package
4. Vérifiez: mvn -version
```

### Problème 5: Problèmes d'encodage UTF-8

```
Symptômes: Caractères accentués affichés mal (áé...à è)

Solutions:
1. Windows CMD: chcp 65001
2. Passez -Dfile.encoding=UTF-8 à Java:
   java -Dfile.encoding=UTF-8 -jar ...
3. Configurez IDE (IntelliJ, Eclipse) en UTF-8
```

### Problème 6: React ne se connecte pas à l'API

```
Erreur: CORS error ou "localhost:8080 refused connection"

Solutions:
1. Vérifiez API en cours d'exécution:
   curl http://localhost:8080/api/health

2. Vérifiez CORS config dans CorsConfig.java

3. Vérifiez port Vite (5174 par défaut):
   npm run dev

4. Proxy Vite vers API:
   vite.config.js: server: { proxy: { '/api': 'http://localhost:8080' } }
```

---

## 📈 Performance et Optimisations

### Mode Basique
- Temps exécution: O(N*C) où N=drones, C=commandes
- Mémoire: O(N + M²) où M=dimension carte
- Pas d'overhead concurrence

### Mode Concurrent
- Temps exécution: O(max(C_i)) pour drones parallèles
- Overhead: Création threads, synchronisation
- Optimal pour N drones >> 1

### Mode Réseau
- Temps: O(transmission) + traitement
- Bande passante: Configuration sérialisée en texte
- Latence réseau: ~1-10ms localhost, 100ms+ réseau

### Optimisations possibles

1. **Serialization**: Utiliser Protobuf au lieu de JSON pour réseau
2. **Caching**: Cache résultats simulations identiques
3. **Connection Pooling**: ThreadPool pour clients serveur
4. **Lazy Loading**: Charger obstacles seulement si needed
5. **Display Optimization**: Rafraîchissement incrémental au lieu de full

---

## 📦 Système de Fichiers Build

### Arborescence post-build

```
drone-simulator/
├── src/                        # Sources (inchangé)
├── target/                     # Sous dossiers créés
│   ├── classes/
│   │   └── com/drone/simulator/  # .class files
│   ├── drone-simulator-1.0.0.jar  # ◄ Fichier exécutable
│   ├── maven-archiver/
│   ├── maven-status/
│   └── generated-sources/
├── web-ui/
│   ├── node_modules/           # Créé par npm install
│   ├── dist/                   # Créé par npm run build (optionnel)
│   └── src/
└── .git/                       # Si versionné Git
```

---

## 🔗 Fichiers de Configuration

### pom.xml

```xml
<!-- Informations du projet -->
<groupId>com.drone</groupId>
<artifactId>drone-simulator</artifactId>
<version>1.0.0</version>

<!-- Parent Spring Boot pour hériter config -->
<parent>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-parent</artifactId>
  <version>3.2.0</version>
</parent>

<!-- Dépendance principale -->
<dependency>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-starter-web</artifactId>
</dependency>

<!-- Build avec Spring Boot Maven Plugin -->
<plugin>
  <groupId>org.springframework.boot</groupId>
  <artifactId>spring-boot-maven-plugin</artifactId>
</plugin>
```

### vite.config.js (Frontend)

```javascript
import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    port: 5174,
    proxy: {
      // Proxie /api vers backend
      '/api': 'http://localhost:8080'
    }
  }
})
```

---

## 🎓 Résumé des Points Importants

**Contraintes à retenir:**

1. **Java 17+** obligatoire (modern Java features)
2. **Port 5000** pour serveur TCP (non privilégié)
3. **Port 8080** pour API REST (Tomcat embedded)
4. **Port 5174** pour frontend React (Vite default)
5. **drones.txt** doit être dans répertoire courant
6. **UTF-8** encoding pour caractères franç Français
7. **Thread safety** critique en mode concurrent

**Fichiers sensibles:**

- `src/main/java/com/drone/simulator/Main.java` - Point d'entrée menu
- `pom.xml` - Configuration Maven (versions critiques)
- `drones.txt` - Configuration drones (format strict)
- `web-ui/package.json` - Dépendances npm
- `web-ui/vite.config.js` - Config proxy API

**Directories essentiels:**

- `src/main/java/` - Code source Java
- `target/` - Build output (créé par Maven)
- `web-ui/src/` - Code React
- `web-ui/node_modules/` - Dépendances npm (créé par npm install)

---

## 📞 Contacts et Ressources

### Documentation Officielle

- [Java 17 Docs](https://docs.oracle.com/en/java/javase/17/)
- [Maven Official](https://maven.apache.org/)
- [Spring Boot Guide](https://spring.io/guides/gs/spring-boot/)
- [React Documentation](https://react.dev/)
- [Vite Documentation](https://vitejs.dev/)

### Outils Online Utiles

- [curl.se](https://curl.se/) - Test API REST via terminal
- [Postman](https://www.postman.com/) - Client HTTP visuel
- [VS Code](https://code.visualstudio.com/) - Éditeur recommandé

### IntelliJ IDEA (IDEs avec bonne intégration Maven)

- [JetBrains IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/) - Gratuit
- Support Maven intégré
- Debugger Java
- Compilation automatique

---

## ✅ Checklist Finalisation

Avant de déployer le projet:

- [ ] Java 17+ installé (`java -version`)
- [ ] Maven 3.6+ installé (`mvn -version`)
- [ ] Node.js 14+ installé (`node -v` et `npm -v`)
- [ ] `mvn clean package` compilation réussie
- [ ] `drones.txt` présent avant exécution
- [ ] `npm install` exécuté dans web-ui/
- [ ] Tous les ports (5000, 8080, 5174) disponibles
- [ ] Encodage console en UTF-8 (si Windows)
- [ ] README.md et DETAILED_README.md finalisés
- [ ] Projet versionné en Git (optionnel)

---

## 📝 Historique de Build

```
Version 1.0.0:
  - Release 2025/2026
  - 4 modes fonctionnels
  - API REST + React UI
  - Concurrent avec locks
  - Networking TCP/IP
  
Prochaines versions possibles:
  - Mode WebSocket (temps réel)
  - Interface 3D (Three.js)
  - Base de données (historique simulations)
  - Authentification (JWT)
  - Tests unitaires complets
  - Docker containerization
```

---

**Document créé:** Mai 2026  
**Version:** 1.0  
**Statut:** Documentation Complète ✅

---

Fin de la documentation détaillée du projet Drone Simulator.
