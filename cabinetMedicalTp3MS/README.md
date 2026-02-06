# TP3 - Rapport
## Architecture Microservices (REST) - Gestion d'un Cabinet Medical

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

## 6. Regles metiers 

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
- GET `/api/patients/{id}`
  <img width="512" height="459" alt="image" src="https://github.com/user-attachments/assets/17a123c2-3c89-4758-b387-742912c9d684" />


### 7.2 Medecin

- PUT `/api/medecins/{id}`
<img width="460" height="512" alt="image" src="https://github.com/user-attachments/assets/b4525f62-8bb2-46a1-953e-e83615b66884" />


### 7.3 Rendezvous

- PATCH `/api/rendezvous/{id}/statut`
<img width="480" height="512" alt="image" src="https://github.com/user-attachments/assets/350f7aba-f1f3-46e8-96cd-0d83ce361fb4" />


### 7.4 Consultation

- POST `/api/consultations` erreur de temps dans le future
 <img width="541" height="633" alt="image" src="https://github.com/user-attachments/assets/fd7b8f00-1690-4d50-b858-7efc1e71b9bc" />

- GET by rendezvous
GET `/api/consultations/rendezvous/{rendezvousId}`

<img width="686" height="523" alt="image" src="https://github.com/user-attachments/assets/43dead5e-697b-430f-bf13-1c8b55e11bde" />



### 7.5 Dossier
- GET `/api/dossiers/patient/{patientId}`

<img width="1600" height="729" alt="image" src="https://github.com/user-attachments/assets/174ad004-6674-4efa-ad0f-7b9cdab7d088" />

