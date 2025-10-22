# Système de Gestion des Inscriptions - Backend

## 📋 Description

Backend API pour un système de gestion des inscriptions développé avec Spring Boot et une architecture hexagonale. Le système permet la gestion des candidatures, documents, notifications et support technique.

## 🚀 Fonctionnalités

### ✅ Fonctionnalités principales
- **Gestion des candidatures** - Création, soumission et suivi des candidatures
- **Gestion des documents** - Upload et vérification des documents avec OCR
- **Système d'authentification** - JWT + OAuth2 (Google, Microsoft)
- **Notifications automatiques** - Emails de réception après soumission
- **Support technique** - Formulaire de contact intégré
- **API REST complète** - Documentation Swagger/OpenAPI

### 📧 Notifications automatiques
- **Email de réception** envoyé automatiquement après soumission de candidature
- **Support technique** avec formulaire de contact
- **Configuration SMTP** pour Gmail

## 🏗️ Architecture

Le projet suit une **architecture hexagonale** (Clean Architecture) :

```
src/main/java/com/enrollment/
├── api/                    # Couche API (Controllers REST)
├── application/            # Couche Application (Use Cases)
├── domain/                 # Couche Domaine (Modèles, Ports)
└── infrastructure/         # Couche Infrastructure (Adapters)
```

### 📁 Structure des packages

- **`api/rest/`** - Contrôleurs REST
- **`application/`** - Cas d'usage et services
- **`domain/`** - Modèles métier et ports
- **`infrastructure/`** - Implémentations techniques

## 🛠️ Technologies utilisées

- **Java 17**
- **Spring Boot 3.x**
- **Spring Security** - Authentification et autorisation
- **Spring Data JPA** - Persistance des données
- **PostgreSQL** - Base de données
- **Flyway** - Migrations de base de données
- **Maven** - Gestion des dépendances
- **Docker** - Containerisation
- **Swagger/OpenAPI** - Documentation API

## 📦 Prérequis

- Java 17+
- Maven 3.6+
- PostgreSQL 13+
- Docker (optionnel)

## 🚀 Installation et démarrage

### 1. Cloner le projet
```bash
git clone <repository-url>
cd Backend
```

### 2. Configuration de la base de données
```bash
# Créer la base de données PostgreSQL
createdb enrollment_db
```

### 3. Configuration des variables d'environnement
Créer un fichier `.env` basé sur `env.example` :
```bash
cp env.example .env
```

Variables importantes :
```env
DB_URL=jdbc:postgresql://localhost:5432/enrollment_db
DB_USERNAME=postgres
DB_PASSWORD=root
MAIL_USERNAME=pategouyannic@gmail.com
MAIL_PASSWORD=Yannd0r#
```

### 4. Compilation et démarrage
```bash
# Compiler le projet
mvn clean compile

# Démarrer l'application
mvn spring-boot:run

# Ou utiliser le script
start-backend.bat
```

### 5. Avec Docker
```bash
# Démarrer avec Docker Compose
docker-compose up -d

# Démarrer en mode développement
docker-compose -f docker-compose.dev.yml up -d
```

## 📚 API Documentation

Une fois l'application démarrée, accédez à la documentation Swagger :

- **Swagger UI** : http://localhost:8080/swagger-ui.html
- **OpenAPI JSON** : http://localhost:8080/v3/api-docs

## 🔗 Endpoints principaux

### Authentification
- `POST /api/authentification/inscription` - Inscription utilisateur
- `POST /api/authentification/connexion` - Connexion utilisateur
- `GET /api/authentification/profil` - Profil utilisateur

### Candidatures
- `GET /api/candidatures` - Liste des candidatures
- `POST /api/candidatures` - Créer une candidature
- `GET /api/candidatures/{id}` - Détails d'une candidature
- `POST /api/candidatures/{id}/soumettre` - Soumettre une candidature

### Documents
- `POST /api/documents/televerser` - Upload de document
- `GET /api/documents/{id}` - Télécharger un document
- `DELETE /api/documents/{id}` - Supprimer un document

### Notifications
- `POST /api/notifications/envoyer` - Envoyer une notification
- `GET /api/notifications` - Liste des notifications

### Support technique
- `GET /api/support/info` - Informations de support
- `POST /api/support/contact` - Envoyer un message de contact

## 📧 Configuration Email

Le système envoie automatiquement des emails de réception après soumission de candidature.

### Configuration SMTP
```yaml
spring:
  mail:
    host: smtp.gmail.com
    port: 587
    username: pategouyannic@gmail.com
    password: Yannd0r#
```

### Support technique
- **Email** : pategouyannic@gmail.com
- **Téléphone** : +237678453886

## 🗄️ Base de données

### Tables principales
- `users` - Utilisateurs du système
- `applications` - Candidatures
- `documents` - Documents uploadés
- `notifications` - Notifications
- `contacts` - Messages de support

### Migrations
Les migrations Flyway sont dans `src/main/resources/db/migration/` :
- `V1__init.sql` - Structure initiale
- `V2__seed_roles_users.sql` - Données de base
- `V3__add_indexes_optimization.sql` - Optimisations
- `V4__add_sample_data.sql` - Données d'exemple
- `V5__create_contacts_table.sql` - Table de support

## 🧪 Tests

```bash
# Exécuter tous les tests
mvn test

# Tests avec couverture
mvn test jacoco:report
```

## 📊 Monitoring

- **Actuator** : http://localhost:8080/actuator
- **Health Check** : http://localhost:8080/actuator/health
- **Metrics** : http://localhost:8080/actuator/metrics

## 🐳 Docker

### Images disponibles
- `enrollment-backend` - Application principale
- `postgres` - Base de données
- `nginx` - Reverse proxy (optionnel)

### Commandes Docker
```bash
# Construire l'image
docker build -t enrollment-backend .

# Démarrer les services
docker-compose up -d

# Voir les logs
docker-compose logs -f

# Arrêter les services
docker-compose down
```

## 🔧 Configuration

### Profils Spring
- `dev` - Développement (H2 en mémoire)
- `postgres` - PostgreSQL local
- `prod` - Production

### Variables d'environnement importantes
```env
# Base de données
DB_URL=jdbc:postgresql://localhost:5432/enrollment_db
DB_USERNAME=postgres
DB_PASSWORD=root

# Email
MAIL_USERNAME=pategouyannic@gmail.com
MAIL_PASSWORD=Yannd0r#

# JWT
JWT_SECRET=mySecretKeyForEnrollmentSystemShouldBe64CharactersLongForHS512Algorithm123456
JWT_EXPIRATION=86400000

# CORS
CORS_ALLOWED_ORIGINS=http://localhost:3000,http://localhost:4200
```

## 📝 Logs

Les logs sont disponibles dans le dossier `logs/` :
- `enrollment-backend.log` - Logs généraux
- `enrollment-backend-error.log` - Logs d'erreurs
- `enrollment-backend-security.log` - Logs de sécurité

## 🤝 Contribution

1. Fork le projet
2. Créer une branche feature (`git checkout -b feature/nouvelle-fonctionnalite`)
3. Commit les changements (`git commit -am 'Ajouter nouvelle fonctionnalité'`)
4. Push vers la branche (`git push origin feature/nouvelle-fonctionnalite`)
5. Créer une Pull Request

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## 👥 Équipe

- **Développeur principal** : [Votre nom]
- **Email** : pategouyannic@gmail.com
- **Support technique** : +237678453886

## 📞 Support

Pour toute question ou problème :
- **Email** : pategouyannic@gmail.com
- **Téléphone** : +237678453886
- **Formulaire de contact** : `/api/support/contact`

---

**Version** : 1.0.0  
**Dernière mise à jour** : $(date)  
**Statut** : ✅ Production Ready
