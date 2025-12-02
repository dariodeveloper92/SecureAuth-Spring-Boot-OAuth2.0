# SecureAuth-Spring-Boot-OAuth2.0
Questo progetto dimostra come implementare un sistema di autenticazione sicuro in un'applicazione full stack.
L'obiettivo è fornire un esempio pratico di login con OAuth2.0, gestione ruoli e protezione delle API REST.

## Tecnologie utilizzate
- Java 21
- Spring Boot
- Spring Security + OAuth2.0
- PostgreSQL/MySQL
- Angular
- Docker
- Kubernetes

## Funzionalità principali
- Registrazione e login sicuro con OAuth2.0
- Gestione ruoli e permessi
- API REST protette con JWT
- Frontend Angular per interfaccia utente
- Deployment con Docker e Kubernetes

## Architettura del progetto
[Angular Frontend] → [Spring Boot REST API] → [Database SQL]  
↓  
[OAuth2.0 Security]

## Setup e Installazione
git clone https://github.com/dariodeveloper92/SecureAuth-Spring-Boot-OAuth2.0.git
cd springboot-oauth2-secureauth
mvn clean install
docker-compose up

## Esempi di utilizzo: 
- curl -H "Authorization: Bearer <token>" http://localhost:8080/api/users 

## Deployment: Spiega come avviare con Docker/Kubernetes: 
- docker build -t secureauth . 
- kubectl apply -f k8s-deployment.yaml