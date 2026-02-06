# TP3 - Rapport
## Architecture Microservices (REST) - Gestion d'un Cabinet Medical

**Etudiant** : [A completer]  
**Encadrant** : Jaouad OUHSSAINE  
**Module** : Systemes Distribues Bases sur les Microservices  
**Etablissement** : Faculte des Sciences de Rabat  
**Date** : [A completer]

---

## 1. Contexte et objectifs

Ce TP correspond a la **troisieme phase** du projet pedagogique evolutif  
**Gestion d'un Cabinet Medical**.  
Il consiste a **faire evoluer l'architecture SOA du TP2** vers une  
**architecture microservices REST**, basee sur des microservices **autonomes**,  
chacun avec sa **propre API** et sa **propre base de donnees**, et un  
**API Gateway** comme point d'entree unique.

Objectifs principaux :
- Mettre en place une architecture **microservices**
- Decoupler totalement les services (code et donnees)
- Supprimer tout module de persistance partage
- Introduire un **API Gateway** pour l'exposition des APIs
- Mettre en oeuvre la communication **REST inter-services**
- Comprendre la difference entre **SOA et Microservices**

---

## 2. Architecture globale

- Microservices metiers autonomes : Patient, Medecin, Rendezvous, Consultation
- Service composite : Dossier Patient (agregation REST)
- API Gateway comme point d'entree unique
- Une base de donnees par microservice (H2)

---

## 3. Ports

- API Gateway : `8080`
- Patient Service : `8082`
- Medecin Service : `8083`
- Rendezvous Service : `8084`
- Consultation Service : `8085`
- Dossier Service : `8086`

---

## 4. Endpoints internes (microservices)

**Patient** (`/internal/api/v1/patients`)
- `GET /`
- `GET /{id}`
- `POST /`
- `PUT /{id}`
- `DELETE /{id}`

**Medecin** (`/internal/api/v1/medecins`)
- `GET /`
- `GET /{id}`
- `POST /`
- `PUT /{id}`
- `DELETE /{id}`

**Rendezvous** (`/internal/api/v1/rendezvous`)
- `GET /`
- `GET /{id}`
- `GET /patient/{id}`
- `GET /medecin/{id}`
- `POST /`
- `PUT /{id}`
- `PATCH /{id}/statut`
- `DELETE /{id}`

**Consultation** (`/internal/api/v1/consultations`)
- `GET /`
- `GET /{id}`
- `GET /rendezvous/{id}`
- `POST /`
- `PUT /{id}`
- `DELETE /{id}`

**Dossier** (`/internal/api/v1/dossiers`)
- `GET /patient/{patientId}`

---

## 5. API externe (via Gateway)

- `/api/patients` -> `/internal/api/v1/patients`
- `/api/medecins` -> `/internal/api/v1/medecins`
- `/api/rendezvous` -> `/internal/api/v1/rendezvous`
- `/api/consultations` -> `/internal/api/v1/consultations`
- `/api/dossiers` -> `/internal/api/v1/dossiers`

---

## 6. Regles metiers (resume)

**Patient**
- Nom obligatoire
- Telephone obligatoire
- Date de naissance non future

**Medecin**
- Nom obligatoire
- Email obligatoire
- Email valide
- Specialite obligatoire

**Rendezvous**
- Date future
- Patient existant
- Medecin existant
- Statut : PLANIFIE, ANNULE, TERMINE
- Statut par defaut : PLANIFIE

**Consultation**
- Rendezvous existant
- Date obligatoire et non future
- Rapport >= 10 caracteres

---

## 7. Captures d'ecran des tests

### 7.1 Patient
- GET `/api/patients`
- POST `/api/patients`
- GET `/api/patients/{id}`
- PUT `/api/patients/{id}`
- DELETE `/api/patients/{id}`

### 7.2 Medecin
- GET `/api/medecins`
- POST `/api/medecins`
- GET `/api/medecins/{id}`
- PUT `/api/medecins/{id}`
- DELETE `/api/medecins/{id}`

### 7.3 Rendezvous
- GET `/api/rendezvous`
- POST `/api/rendezvous`
- GET `/api/rendezvous/{id}`
- GET `/api/rendezvous/patient/{id}`
- GET `/api/rendezvous/medecin/{id}`
- PATCH `/api/rendezvous/{id}/statut`
- DELETE `/api/rendezvous/{id}`

### 7.4 Consultation
- GET `/api/consultations`
- POST `/api/consultations`
- GET `/api/consultations/{id}`
- GET `/api/consultations/rendezvous/{id}`
- PUT `/api/consultations/{id}`
- DELETE `/api/consultations/{id}`

### 7.5 Dossier
- GET `/api/dossiers/patient/{patientId}`

