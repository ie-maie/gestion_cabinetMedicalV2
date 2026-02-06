# TP2 – Mise en œuvre d’une architecture orientée services (SOA)

## 1. Introduction

Ce dépôt contient le livrable du **TP2**

Le travail consiste à transformer une application monolithique de gestion d’un cabinet médical en une **architecture orientée services (SOA)**, en séparant les services métiers et en utilisant un **ESB Apache Camel** comme point d’entrée unique.

----------------------------------------------

## 2. Objectifs du TP

* Mettre en place une architecture SOA basée sur des services indépendants.
* Centraliser l’accès externe via un ESB.
* Séparer la couche données, la logique métier et l’exposition des API.
* Exposer et tester des API REST conformes à l’énoncé.

---

## 3. Architecture générale

Le projet est structuré sous forme d’un **projet Maven multi-modules**.

### Modules du projet

* `cabinet-repo` : module commun de persistance (entités JPA et repositories).
* `patient-service-api` : service métier Patient.
* `medecin-service-api` : service métier Médecin.
* `rendezvous-service-api` : service métier Rendez-vous.
* `consultation-service-api` : service métier Consultation.
* `cabinet-esb` : ESB Apache Camel (point d’entrée unique).

---

## 4. Module cabinet-repo

Ce module centralise le modèle de données et l’accès à la base de données.

### Contenu

* Entités JPA : `Patient`, `Medecin`, `RendezVous`, `Consultation`.
* Interfaces Spring Data JPA correspondantes.

Aucune logique métier n’est implémentée dans ce module. Il se limite strictement aux opérations CRUD.

---

## 5. Services métiers

Chaque service métier expose une **API REST interne** et implémente les règles de gestion définies dans l’énoncé.

### 5.1 Patient Service

* Port : 8082
* API interne : `/internal/api/v1/patients`

Fonctionnalités :

* Création, consultation, modification et suppression des patients.
* Validation des règles métiers (nom obligatoire, téléphone obligatoire, date de naissance valide, etc.).

---

### 5.2 Médecin Service

* Port : 8083
* API interne : `/internal/api/v1/medecins`

Fonctionnalités :

* Gestion des médecins.
* Validation du nom, de l’email et de la spécialité.

---

### 5.3 Rendez-vous Service

* Port : 8084
* API interne : `/internal/api/v1/rendezvous`

Fonctionnalités :

* Gestion des rendez-vous.
* Vérification de l’existence du patient et du médecin.
* Gestion des statuts : PLANIFIE, ANNULE, TERMINE.

---

### 5.4 Consultation Service

* Port : 8085
* API interne : `/internal/api/v1/consultations`

Fonctionnalités :

* Gestion des consultations médicales.
* Liaison obligatoire avec un rendez-vous existant.
* Validation de la date et du rapport de consultation.

---

## 6. Module cabinet-esb

Le module `cabinet-esb` constitue le **point d’entrée unique** pour les clients externes.

* Port : 8080
* Technologie principale : Apache Camel

Rôles principaux :

* Exposer les endpoints publics `/api/...`.
* Router les requêtes vers les APIs internes des services métiers.

---

## 7. Endpoints exposés

L’ESB assure le mapping entre les APIs externes et internes conformément à l’énoncé du TP.

Exemples :

* `/api/patients` → `/internal/api/v1/patients`
* `/api/medecins` → `/internal/api/v1/medecins`
* `/api/rendezvous` → `/internal/api/v1/rendezvous`
* `/api/consultations` → `/internal/api/v1/consultations`

---

## 8. Tests des APIs

Les APIs ont été testées à l’aide de POSTMAN.


#### POST patient
  *example API externe :
  
  <img width="618" height="772" alt="image" src="https://github.com/user-attachments/assets/163a244f-16ef-4f6c-b49b-8b1b2f0d06e3" />

  *example API interne :

  <img width="607" height="772" alt="image" src="https://github.com/user-attachments/assets/591c23c5-32e9-43b8-8148-87845aacf05b" />


#### GET patients
  **API externe :
  
  <img width="677" height="810" alt="image" src="https://github.com/user-attachments/assets/4c3ab45c-8f10-4514-8723-162be4be41b6" />

  **API interne :
  <img width="641" height="811" alt="image" src="https://github.com/user-attachments/assets/6577c372-7c5c-4853-ae54-d44f6d0e360b" />

  


#### GET medecins
<img width="781" height="642" alt="image" src="https://github.com/user-attachments/assets/dd731672-f057-4071-8af4-324ac445b734" />
#### PUT medcins


#### PATCH statut rendez-vous


