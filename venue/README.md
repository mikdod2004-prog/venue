# Venue Application

Spring Boot application per la gestione di venue, eventi, e prenotazioni.

## Quick Start

### Prerequisiti
- Java 17+
- PostgreSQL 12+
- Maven 3.9+

### Setup Locale

```bash
git clone <repository-url>
cd venue
cp .env.example .env
nano .env
```

Esegui con Maven:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=local"
```

## Docker

```bash
docker build -t venue:latest .
cp .env.example .env
docker-compose -f docker-compose.example.yml up -d
```

## Configurazione

### Profili Spring
- **local** - Sviluppo locale
- **prod** - Produzione
- **default** - Fallback

### Variabili d'Ambiente

| Variabile | Descrizione |
|-----------|-------------|
| `DB_HOST` | Host PostgreSQL |
| `DB_PORT` | Porta PostgreSQL |
| `DB_NAME` | Nome database |
| `DB_USERNAME` | Username DB |
| `DB_PASSWORD` | Password DB |
| `JWT_SECRET` | Chiave JWT |
| `MAIL_USERNAME` | Email mittente |
| `MAIL_PASSWORD` | App-password email |

## Sicurezza

Vedi SECURITY.md per guida completa.

### Best Practices
- Non committare il `.env` reale
- Usa variabili d'ambiente per i segreti
- Genera JWT_SECRET: `openssl rand -base64 32`
- Cambia credenziali di default

## Comandi Utili

```bash
mvn clean package -DskipTests
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Dspring.profiles.active=local"
java -Dspring.profiles.active=prod -jar target/venue-1.0-SNAPSHOT.jar
```

## Struttura

```
venue/
├── .env                        # NON committare
├── .env.example                # Template
├── SECURITY.md                 # Guida sicurezza
├── Dockerfile
├── docker-compose.example.yml
├── pom.xml
├── README.md
└── src/main/
    ├── java/com/venue/app/
    │   ├── controller/
    │   ├── service/
    │   ├── repository/
    │   ├── model/
    │   ├── config/
    │   └── util/
    └── resources/
        ├── application.properties
        ├── application-local.properties
        └── application-prod.properties
```

## Troubleshooting

- PostgreSQL connection: Verifica DB_HOST, DB_PORT in .env
- JWT_SECRET non trovato: Verifica JWT_SECRET in .env e profilo active
- Email non inviata: Usa app-password di Gmail con 2FA

---

⚠️ Non committare mai il `.env` con credenziali reali!

