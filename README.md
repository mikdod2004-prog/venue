README - Venue Application Full Stack
Applicazione completa per la gestione di venue, eventi e prenotazioni. Il progetto è composto da un backend REST API in Spring Boot e un frontend in Angular basato su standalone components.

Funzionalità Principali
• Autenticazione - Sistema di login sicuro basato su JWT con auth interceptor.
• Gestione Eventi - Creazione, visualizzazione e modifica di eventi.
• Prenotazioni & Posti - Sistema di prenotazione di posti e gestione dei costi.
• Gestione Menu - Creazione e gestione menu, categorie e relative promozioni.
• Pagamenti - Integrazione per la gestione dei pagamenti pendenti.
• Gestione Utenti - Visualizzazione e gestione dei clienti.
• Notifiche Email - Integrazione servizio email per avvisi.
• Layout Personalizzato - Gestione layout dinamici per gli specifici eventi.

Prerequisiti
• Node.js (v18+) e npm
• Angular CLI
• Java 17+
• PostgreSQL 12+
• Maven 3.9+
• Docker (opzionale)

Struttura del Progetto
// MODIFICA: creata struttura unificata backend e frontend
venue-project/
├── backend/
│ ├── src/main/java/com/venue/app/
│ ├── src/main/resources/
│ ├── .env.example
│ ├── Dockerfile & docker-compose.yml
│ └── pom.xml
└── frontend/
├── src/
├── proxy.conf.json
└── package.json

Quick Start - Sviluppo Locale

Clonare il repository
git clone 
cd venue-project

Setup del Backend (Spring Boot)
Configura le variabili d'ambiente:

MODIFICA: comandi per setup e configurazione ambiente backend
cd backend
cp .env.example .env

Edita il file .env con i tuoi dati reali
NON committare mai il file .env
Esempio di file .env:

MODIFICA: configurazione variabili ambiente database e JWT
DB_HOST=localhost
DB_PORT=5432
DB_NAME=venue_db
DB_USERNAME=postgres
DB_PASSWORD=tuapassword
JWT_SECRET=il_tuo_jwt_secret_sicuro
MAIL_USERNAME=tuaemail@gmail.com
MAIL_PASSWORD=app_password_gmail

Avvia il backend:
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=local"

Setup del Frontend (Angular)
In un nuovo terminale:
cd frontend
npm install
npm start

Script e Comandi Utili
Frontend (npm)
Script Descrizione
npm start Avvia il dev server
npm run build Build ottimizzata per la produzione
npm run watch Build in watch mode
npm test Esegue unit tests con Vitest
ng generate component Genera un nuovo componente Angular

Backend (Maven)
Comando Descrizione
mvn clean package -DskipTests Build del JAR di produzione
mvn test Esegue i test
mvn clean Pulisce i file compilati
java -Dspring.profiles.active=prod -jar target/venue-1.0.jar Run con JAR in produzione

Note di Sviluppo
• Frontend: Progetto basato su standalone components, SSR e typed reactive forms.
• Backend: Tre profili di base (local, prod, default).
• Genera un JWT_SECRET sicuro usando: openssl rand -base64 32

Utilizzo con Docker (Backend)

MODIFICA: comandi per build e avvio container Docker
docker build -t venue:latest .
cp .env.example .env
docker-compose -f docker-compose.example.yml up -d
docker-compose logs -f venue-app
docker ps

Security Best Practices
DO:
• Usare .env.example come template.
• Generare JWT_SECRET complessi.
• Ruotare regolarmente le chiavi.

DON'T:
• Non committare credenziali reali né il file .env.
• Non loggare le credenziali o i token JWT.
• Non hardcodare i segreti nel codice sorgente.

Troubleshooting
Problema Soluzione
Cannot connect to PostgreSQL Verifica DB_HOST, DB_PORT, DB_NAME nel .env backend.
JWT_SECRET not found Assicurati che sia nel .env e che il profilo locale sia attivo.
Port 8080 already in use Libera la porta 8080 o modificala in application.properties.
Docker build fails Esegui mvn clean prima di docker build.

