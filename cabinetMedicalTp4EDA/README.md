# TP4 - Mise en oeuvre d'une architecture Event-Driven (EDA) avec Kafka

## 1. Contexte du TP
Dans le TP3, les microservices communiquaient surtout en REST synchrone.
Dans ce TP4, on passe a une communication asynchrone basee sur Kafka pour reduire le couplage entre services et implementer une Saga par choregraphie.

## 2. Objectifs pedagogiques
Ce TP permet de:
- Mettre en place un broker d'evenements (Kafka + Zookeeper).
- Publier et consommer des evenements entre microservices.
- Supprimer les appels REST inter-services critiques.
- Implementer une transaction distribuee compensee (Saga choreography).
- Comprendre la consistance eventuelle.

## 3. Architecture realisee
Projet parent multi-modules: `cabinetMedicalTp4EDA`

Modules:
- `api-gateway` (port 8080)
- `patient-service` (port 8082)
- `medecin-service` (port 8083)
- `rendezvous-service` (port 8084)
- `consultation-service` (port 8085)
- `billing-service` (port 8086)

Infrastructure:
- `docker-compose.yml` avec `zookeeper` et `kafka`
- Broker expose: `localhost:9092`

## 4. Flux d'evenements implementes
- `patient-service` publie `patient.created`
- `medecin-service` publie `medecin.created`
- `rendezvous-service` consomme `patient.created` + `medecin.created`, puis publie:
- `rendezvous.created` (si validation OK)
- `rendezvous.rejected` (si patient/medecin inexistant)
- `consultation-service` consomme `rendezvous.created`, cree une consultation, puis publie `consultation.created`
- `billing-service` consomme `consultation.created`, puis publie:
- `facture.created` (succes)
- `facture.failed` (echec)
- `rendezvous-service` consomme `facture.failed` et publie `rendezvous.cancelled` (compensation Saga)

## 5. Endpoints REST (via Gateway)
Base URL externe: `http://localhost:8080`

- `GET/POST /api/patients`
- `GET/PUT/DELETE /api/patients/{id}`
- `GET/POST /api/medecins`
- `GET/PUT/DELETE /api/medecins/{id}`
- `GET/POST /api/rendezvous`
- `GET/DELETE /api/rendezvous/{id}`
- `PUT /api/rendezvous/{id}/statut`
- `GET /api/rendezvous/patient/{id}`
- `GET /api/rendezvous/medecin/{id}`
- `GET /api/consultations`
- `GET /api/consultations/{id}`
- `GET /api/consultations/rendezvous/{id}`
- `GET /api/factures`
- `GET /api/factures/{id}`

## 6. Lancement du projet
1. Demarrer Kafka/Zookeeper:
```bash
docker compose up -d
```
2. Compiler tous les modules:
```bash
..\cabinetMedicalTp3MS\api-gateway\mvnw.cmd -DskipTests compile -f pom.xml
```
3. Demarrer les services Spring Boot (un terminal par module) dans cet ordre conseille:
- patient-service
- medecin-service
- rendezvous-service
- consultation-service
- billing-service
- api-gateway

## 7. Resultats de verification
Verification automatique executee:
- Commande: `..\cabinetMedicalTp3MS\api-gateway\mvnw.cmd -q test -f pom.xml`
- Resultat: `SUCCES (build/test Maven OK)`

## 7.1 Preuve demarrage infrastructure Kafka (Docker)
Capture a inclure: execution de `docker compose up -d` au niveau du projet parent.

Points verifies par la capture:
- images `confluentinc/cp-zookeeper:7.6.1` et `confluentinc/cp-kafka:7.6.1` telechargees
- reseau Docker du projet cree
- conteneurs `zookeeper` et `kafka` demarres avec succes

Conclusion: l'infrastructure EDA de base (Event Broker Kafka + Zookeeper) est operationnelle.

![Demarrage Kafka/Zookeeper avec Docker](captures/docker.png)

## 8. Ce que nous avons appris
- Difference pratique entre communication synchrone (REST) et asynchrone (Kafka).
- Mise en place d'une projection locale pour eviter la dependance forte entre services.
- Gestion d'une logique metier distribuee par evenements.
- Principe de compensation dans une Saga sans orchestrateur central.
- Impact de la consistance eventuelle sur le design des APIs.

## 9. Captures de tests
Captures Postman inserees depuis le dossier `captures/`.

Collection Postman prete:
- `docs/postman/cabinetMedicalTp4EDA.postman_collection.json`





2. `02-post-patient.png`
![POST patient](captures/postpatient.png)



4. `04-post-medecin.png`
![POST medecin](captures/postmedcin.png)

5. `05-post-rendezvous.png`
![POST rendezvous](captures/rendezvous.png)

6. `06-get-consultations.png`
![GET consultations](captures/consultation.png)

7. `07-get-factures.png`
![GET factures](captures/facture.png)

8. `08-saga-facture-failed-rendezvous-cancelled.png`
![Saga compensation - rendezvous cancelled](captures/cancelled.png)

Explication du status `CANCELLED`:
- Dans ce test, un echec de facturation est force dans `billing-service`.
- `billing-service` publie alors l'evenement `facture.failed`.
- `rendezvous-service` consomme cet evenement et applique la compensation Saga.
- Le rendez-vous initialement cree est mis a jour avec `status = CANCELLED`.

## 10. Note d'experimentation (test Saga)
Pour demontrer le cas de compensation de facon deterministe, un mode d'experimentation a ete active temporairement dans `billing-service` via la propriete:

`billing.force-failure=true`

Ce mode provoque volontairement un echec de facturation afin de declencher `facture.failed` puis la compensation `rendezvous.cancelled`.

En execution nominale, cette propriete doit etre remise a:

`billing.force-failure=false`
