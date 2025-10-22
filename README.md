# 🎓 Système de Gestion des Inscriptions

[![Java](https://img.shields.io/badge/java-17-orange)]()
[![Spring Boot](https://img.shields.io/badge/spring%20boot-3.2.0-green)]()
[![Angular](https://img.shields.io/badge/angular-20-red)]()
[![PostgreSQL](https://img.shields.io/badge/postgresql-15-blue)]()
[![License](https://img.shields.io/badge/license-MIT-blue)]()

## 📋 Vue d'Ensemble

Système complet de gestion des inscriptions et candidatures universitaires avec :
- **Backend** : API REST Spring Boot 3.2 + Architecture Hexagonale
- **Frontend** : Application Angular 20 moderne et réactive
- **Base de données** : PostgreSQL 15 (+ H2 pour développement)

---

## 🚀 Démarrage Rapide

### ⚡ Quick Start (3 étapes)

```bash
# 1. Backend
cd Backend
mvn spring-boot:run

# 2. Frontend (dans un autre terminal)
cd Frontend
npm install
npm start

# 3. Ouvrir l'application
# Frontend : http://localhost:4200
# Backend : http://localhost:8080
# Swagger : http://localhost:8080/swagger-ui.html
```

---

## 📊 Services et URLs

| Service | URL | Description |
|---------|-----|-------------|
| **🎨 Frontend** | http://localhost:4200 | Application Angular |
| **🔧 Backend API** | http://localhost:8080 | API REST |
| **📚 Swagger UI** | http://localhost:8080/swagger-ui.html | Documentation interactive |
| **❤️ Health Check** | http://localhost:8080/actuator/health | État du backend |
| **📊 Metrics** | http://localhost:8080/actuator/metrics | Métriques de performance |

---

## 🏗️ Architecture

### Backend - Architecture Hexagonale (Clean Architecture)

```
Backend/src/main/java/com/enrollment/
│
├── 🎯 domain/              # Logique métier PURE (0 dépendance)
│   ├── auth/               # Authentification
│   ├── application/        # Candidatures
│   ├── document/           # Documents
│   └── notification/       # Notifications
│
├── 🔧 application/         # Use Cases
│   ├── auth/usecase/
│   ├── application/usecase/
│   ├── document/usecase/
│   └── notification/usecase/
│
├── 🔌 infrastructure/      # Adaptateurs
│   ├── persistence/        # JPA/PostgreSQL
│   ├── security/           # JWT/OAuth2
│   ├── storage/            # Stockage fichiers
│   ├── ocr/                # OCR Tesseract
│   └── notification/       # Email/SMS
│
└── 🌐 api/                 # Controllers REST
    └── rest/
```

**Principe de dépendance :**
```
API → APPLICATION → DOMAIN ← INFRASTRUCTURE
```

---

## 🎯 Fonctionnalités

### ✅ Backend
- 🔐 **Authentification JWT + OAuth2** (Google, Microsoft)
- 📝 **Gestion candidatures** : Workflow complet (brouillon → soumise → validée)
- 📄 **Gestion documents** : Upload, OCR, vérification, stockage local/S3
- 🔔 **Notifications** : Email (JavaMail), SMS (Twilio), in-app
- 👥 **Gestion utilisateurs** : Rôles (CANDIDATE, AGENT, ADMIN)
- 📊 **Monitoring** : Prometheus, Actuators, métriques
- 🐳 **Docker** : Production ready avec Nginx
- 📚 **Documentation** : Swagger/OpenAPI 100%

### ✅ Frontend
- 🔐 **Authentification UI** : Login, Register, Profile
- 📊 **Dashboard** : Statistiques et graphiques (Chart.js)
- 📝 **Candidatures** : Création avec stepper, liste, détails
- 📄 **Documents** : Upload avec aperçu
- 🔔 **Notifications** : Centre de notifications
- 🔒 **Sécurité** : 
  - Vérification automatique token expiré
  - Déconnexion automatique après 24h
  - Gestion erreurs 401/403
  - Déconnexion robuste (fonctionne même si backend down)
- 🎨 **UI/UX** : Interface moderne et responsive

---

## 🔌 API Endpoints Principaux

### 🔐 Authentification (`/api/authentification`)

| Méthode | Endpoint | Description | Auth |
|---------|----------|-------------|------|
| POST | `/inscription` | Créer un compte | ❌ Public |
| POST | `/connexion` | Se connecter (JWT) | ❌ Public |
| GET | `/profil` | Obtenir profil | ✅ JWT |
| POST | `/deconnexion` | Se déconnecter | ✅ JWT |

### 📝 Candidatures (`/api/candidatures`)

| Méthode | Endpoint | Description | Auth |
|---------|----------|-------------|------|
| POST | `/` | Créer candidature | ✅ JWT |
| GET | `/` | Lister toutes | ✅ JWT |
| GET | `/{id}` | Détails | ✅ JWT |
| POST | `/{id}/soumettre` | Soumettre | ✅ JWT |
| PUT | `/{id}/statut` | Modifier statut | ✅ JWT (AGENT/ADMIN) |

### 📄 Documents (`/api/documents`)

| Méthode | Endpoint | Description | Auth |
|---------|----------|-------------|------|
| POST | `/televerser` | Upload document | ✅ JWT |
| GET | `/{id}` | Obtenir document | ✅ JWT |
| GET | `/candidature/{id}` | Docs d'une candidature | ✅ JWT |
| POST | `/{id}/verifier` | Vérifier (OCR) | ✅ JWT |
| DELETE | `/{id}` | Supprimer | ✅ JWT |

📖 **Documentation complète** : http://localhost:8080/swagger-ui.html

---

## 🛠️ Technologies

### Backend
- ☕ Java 17
- 🍃 Spring Boot 3.2.0
- 🔒 Spring Security 6.2 + JWT
- 🗄️ PostgreSQL 15 / H2
- 🔑 OAuth2 (Google, Microsoft)
- 📊 Prometheus + Actuators
- 🐳 Docker + Docker Compose
- 📝 SpringDoc OpenAPI 3
- 🔍 Tesseract OCR
- 📧 Spring Mail + Twilio SMS
- 📦 AWS S3 SDK
- 🗺️ MapStruct
- 🔄 Flyway

### Frontend
- 🅰️ Angular 20.3.6
- 📘 TypeScript 5.8.3
- 🔄 RxJS 7.8.2
- 🎨 SCSS + Tailwind CSS v3
- 📊 Chart.js (graphiques)
- 🔐 JWT Authentication
- 🛡️ Route Guards
- 🔧 HTTP Interceptors

---

## 💻 Configuration Développement

### 1️⃣ Démarrer PostgreSQL

**Option A : Docker (Recommandé)**
```bash
cd Backend
docker-compose -f docker-compose.postgres.yml up -d
```

**Option B : PostgreSQL installé localement**
```bash
# Vérifier que PostgreSQL est démarré
netstat -ano | findstr :5432
```

### 2️⃣ Démarrer le Backend

```bash
cd Backend

# Avec Maven
mvn spring-boot:run

# Ou dans IntelliJ IDEA
# Run 'EnrollmentBackendApplication'
```

**Vérification :**
```bash
curl http://localhost:8080/actuator/health
# {"status":"UP"}
```

### 3️⃣ Démarrer le Frontend

```bash
cd Frontend

# Installer les dépendances (première fois)
npm install

# Lancer le serveur de développement
npm start

# Le serveur démarre sur http://localhost:4200
# Le proxy redirige /api vers http://localhost:8080
```

---

## 👤 Comptes de Test

Après avoir démarré le backend, utilisez ces comptes :

### Candidat
```
Email    : candidate@test.com
Password : password123
Rôle     : CANDIDATE
```

### Agent
```
Email    : agent@test.com
Password : password123
Rôle     : AGENT
```

### Administrateur
```
Email    : admin@test.com
Password : password123
Rôle     : ADMIN
```

---

## 🔧 Configuration

### Backend (application.yml)

**Profils disponibles :**
- `dev` : H2 en mémoire (développement rapide)
- `postgres` : PostgreSQL (recommandé pour développement)
- `prod` : PostgreSQL production

**Variables d'environnement clés :**
```bash
# Base de données
DB_URL=jdbc:postgresql://localhost:5432/enrollment_db
DB_USERNAME=postgres
DB_PASSWORD=root

# JWT
JWT_SECRET=<votre-clé-secrète-64-caractères>
JWT_EXPIRATION=86400000  # 24 heures

# CORS
CORS_ALLOWED_ORIGINS=http://localhost:4200

# Email (optionnel)
MAIL_HOST=smtp.gmail.com
MAIL_USERNAME=your-email@gmail.com
MAIL_PASSWORD=your-app-password

# SMS Twilio (optionnel)
TWILIO_ACCOUNT_SID=your-account-sid
TWILIO_AUTH_TOKEN=your-auth-token
```

### Frontend (proxy.conf.json)

Le proxy redirige automatiquement les requêtes `/api/**` vers le backend :

```json
{
  "/api": {
    "target": "http://localhost:8080",
    "secure": false,
    "changeOrigin": true,
    "logLevel": "debug"
  }
}
```

---

## 🐛 Dépannage

### Backend ne démarre pas

**Erreur : Port 8080 déjà utilisé**
```bash
# Windows
netstat -ano | findstr :8080
taskkill /F /PID <PID>

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

**Erreur : PostgreSQL non connecté**
```bash
# Démarrer PostgreSQL avec Docker
cd Backend
docker-compose -f docker-compose.postgres.yml up -d

# Vérifier la connexion
psql -U postgres -h localhost -p 5432
```

**Erreur de compilation Java**
```bash
# Nettoyer et recompiler
cd Backend
mvn clean install -DskipTests
```

### Frontend ne compile pas

**Erreur : node_modules manquant**
```bash
cd Frontend
npm install
```

**Erreur : Port 4200 déjà utilisé**
```bash
# Windows
netstat -ano | findstr :4200
taskkill /F /PID <PID>

# Linux/Mac
lsof -i :4200
kill -9 <PID>
```

**Erreur : Cache Angular corrompu**
```bash
cd Frontend
rm -rf .angular node_modules
npm install
npm start
```

**Erreur 403 Forbidden**
- Vérifier que vous êtes connecté
- Vider le cache : `localStorage.clear()` dans la console (F12)
- Se reconnecter

---

## 📚 Scripts Utiles

### Backend

```bash
# Démarrage simple
cd Backend
mvn spring-boot:run

# Avec profil spécifique
mvn spring-boot:run -Dspring-boot.run.profiles=postgres

# Build production
mvn clean package -DskipTests

# Nettoyer
mvn clean
```

### Frontend

```bash
# Installation dépendances
npm install

# Démarrage
npm start

# Build production
npm run build

# Nettoyer cache
rm -rf .angular node_modules
npm install
```

---

## 🐳 Docker & Production

### Lancer avec Docker

```bash
cd Backend
docker-compose up -d

# Services disponibles :
# - Backend : http://localhost:8080
# - PostgreSQL : localhost:5432
# - Nginx : http://localhost:80
# - Prometheus : http://localhost:9090
```

### Arrêter les services

```bash
docker-compose down
```

### Voir les logs

```bash
docker-compose logs -f enrollment-backend
```

---

## 📁 Structure du Projet

```
gestion_inscription/
│
├── Backend/                    # API REST Spring Boot
│   ├── src/main/java/
│   │   └── com/enrollment/
│   │       ├── api/            # REST Controllers
│   │       ├── application/    # Use Cases
│   │       ├── domain/         # Logique métier
│   │       └── infrastructure/ # Adaptateurs
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   └── db/migration/       # Scripts SQL Flyway
│   ├── pom.xml
│   ├── docker-compose.yml
│   └── start-backend.bat       # Script de démarrage Windows
│
├── Frontend/                   # Application Angular
│   ├── src/app/
│   │   ├── components/         # Composants UI
│   │   ├── services/           # Services HTTP
│   │   ├── guards/             # Route Guards
│   │   ├── interceptors/       # HTTP Interceptors
│   │   └── models/             # Modèles TypeScript
│   ├── package.json
│   ├── angular.json
│   ├── proxy.conf.json         # Configuration proxy
│   ├── tailwind.config.js      # Configuration Tailwind
│   └── postcss.config.js       # Configuration PostCSS
│
└── README.md                   # Ce fichier
```

---

## ✨ Fonctionnalités Clés

### 🔐 Authentification & Sécurité
- ✅ JWT avec expiration 24h
- ✅ OAuth2 (Google, Microsoft)
- ✅ Vérification automatique token expiré (Frontend)
- ✅ Déconnexion automatique après inactivité
- ✅ Déconnexion robuste (fonctionne offline)
- ✅ Gestion erreurs 401/403 avec messages explicatifs
- ✅ Protection des routes (Route Guards)
- ✅ Intercepteurs HTTP (Auth, Error)

### 📝 Gestion des Candidatures
- ✅ Création avec formulaire multi-étapes (stepper)
- ✅ États : DRAFT, PREVALIDATED, IN_REVIEW, APPROVED, REJECTED
- ✅ Soumission avec validation
- ✅ Suivi et historique

### 📄 Gestion des Documents
- ✅ Upload multi-fichiers
- ✅ Types : ID, Passeport, Diplôme, Photo, etc.
- ✅ OCR automatique (Tesseract)
- ✅ Détection doublons (checksum)
- ✅ Stockage local ou S3

### 🔔 Notifications
- ✅ Multi-canal : Email, SMS, In-App
- ✅ Templates personnalisables
- ✅ Suivi d'envoi (PENDING, SENT, FAILED)

### 📊 Monitoring
- ✅ Spring Boot Actuators
- ✅ Prometheus metrics
- ✅ Health checks
- ✅ Logs structurés (Logback)

---

## 🧪 Tester l'Application

### 1. Ouvrir l'application
```
http://localhost:4200
```

### 2. Se connecter
- Email : `candidate@test.com`
- Password : `password123`

### 3. Tester les fonctionnalités
- ✅ Créer une candidature
- ✅ Téléverser des documents
- ✅ Soumettre la candidature
- ✅ Voir les notifications
- ✅ Se déconnecter (instantané!)

### 4. Tester avec Swagger
```
http://localhost:8080/swagger-ui.html
```
- Cliquer sur "Authorize"
- Se connecter via `/api/authentification/connexion`
- Copier le token JWT
- Tester tous les endpoints

---

## 🔒 Sécurité

### Backend
- ✅ CORS configuré
- ✅ JWT avec HS512
- ✅ Validation Bean Validation
- ✅ SQL injection protection (JPA)
- ✅ XSS protection
- ✅ CSRF disabled (API stateless)

### Frontend
- ✅ HTTP-only cookies (recommandé)
- ✅ Token expiration check
- ✅ Auto-logout sur 401/403
- ✅ Sanitization des inputs
- ✅ Route guards
- ✅ Meta tags anti-cache

---

## 📦 Build Production

### Backend

```bash
cd Backend
mvn clean package -DskipTests

# JAR dans : target/gestion-inscription-0.0.1-SNAPSHOT.jar

# Lancer en production
java -jar target/gestion-inscription-0.0.1-SNAPSHOT.jar \
  --spring.profiles.active=prod
```

### Frontend

```bash
cd Frontend
npm run build

# Fichiers dans : dist/frontend/

# Servir avec un serveur HTTP
npx http-server dist/frontend
```

---

## 🐳 Docker Production

```bash
# Backend + PostgreSQL + Nginx
cd Backend
docker-compose up -d

# Frontend (build puis nginx)
cd Frontend
npm run build
# Copier dist/ vers nginx/html/
```

---

## 📝 Changelog

### Version 1.0.0 (2025-10-21)

**Backend :**
- ✅ Architecture Hexagonale complète
- ✅ Authentification JWT + OAuth2
- ✅ CRUD Candidatures avec workflow
- ✅ Upload documents avec OCR
- ✅ Notifications multi-canal
- ✅ Monitoring Prometheus
- ✅ Docker ready

**Frontend :**
- ✅ Angular 20 + TypeScript 5.8
- ✅ Interface authentification complète
- ✅ Dashboard avec Chart.js
- ✅ Gestion candidatures et documents
- ✅ Gestion session robuste (auto-logout, token check)
- ✅ Déconnexion fiable
- ✅ Proxy configuré
- ✅ Tailwind CSS v3

**Corrections :**
- 🔧 OAuth2AuthenticationSuccessHandler.java : Imports corrigés
- 🔧 Frontend : Ordre paramètres uploadDocument corrigé
- 🔧 Frontend : Déconnexion robuste (fonctionne offline)
- 🔧 Frontend : Vérification auto token expiré
- 🔧 Tailwind CSS : Downgrade v3 (compatibilité Angular 20)

---

## 🤝 Contribution

1. Fork le projet
2. Créer une branche (`git checkout -b feature/AmazingFeature`)
3. Commit les changements (`git commit -m 'Add AmazingFeature'`)
4. Push la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

---

## 📄 Licence

MIT License - Voir LICENSE pour plus de détails

---

## 📞 Support

Pour toute question ou problème :
1. Consulter la **documentation Swagger** : http://localhost:8080/swagger-ui.html
2. Vérifier les **logs** : `Backend/logs/enrollment-backend.log`
3. Consulter ce README

---

<div align="center">

**🎉 Développé avec ❤️ en suivant les meilleures pratiques**

**Status : ✅ Production Ready**

**Version : 1.0.0**

---

### 🔗 Liens Rapides

[Frontend](http://localhost:4200) | [API](http://localhost:8080) | [Swagger](http://localhost:8080/swagger-ui.html) | [Health](http://localhost:8080/actuator/health)

---

_⭐ Si ce projet vous a aidé, n'hésitez pas à lui donner une étoile !_

</div>
