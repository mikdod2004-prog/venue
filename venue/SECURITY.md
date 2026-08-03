# Sicurezza - Venue Application

## Best Practices

### DO's
1. Usa variabili d'ambiente per tutti i segreti
   ```bash
   export DB_PASSWORD="your_secure_password"
   export JWT_SECRET="your_base64_secret"
   export MAIL_PASSWORD="your_app_password"
   ```

2. Genera chiavi segrete sicure
   ```bash
   openssl rand -base64 32
   openssl rand -base64 16
   ```

3. Usa `.env` per sviluppo locale (non committare)

4. Profili Spring per ambienti diversi
   ```bash
   java -jar venue.jar --spring.profiles.active=local
   java -jar venue.jar --spring.profiles.active=prod
   ```

5. Commita file template con placeholder
   - `.env.example`
   - `application-local.properties`
   - `application-prod.properties`

### DON'Ts
1. NON committare `.env` reale
2. NON hardcodare segreti nel codice
3. NON usare password di default
4. NON loggare segreti
   ```java
   log.info("Database connection established");
   ```

## Setup Iniziale

```bash
git clone <repo>
cd venue
cp .env.example .env
```

Modifica `.env`:
```bash
DB_PASSWORD=your_actual_password
MAIL_USERNAME=your_email@gmail.com
MAIL_PASSWORD=your_app_password
JWT_SECRET=<openssl rand -base64 32>
```

Verifica `.env` nel `.gitignore`:
```bash
cat .gitignore | grep ".env"
```

Esegui:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=local"
```

## Produzione

1. NON caricare `.env`
2. Usa variabili d'ambiente del sistema
3. Usa Docker Secrets o Kubernetes Secrets
4. Usa Vault/Secret Manager

```bash
docker run -e spring.profiles.active=prod \
           -e DB_PASSWORD=${DB_PASSWORD} \
           -e JWT_SECRET=${JWT_SECRET} \
           venue:latest
```

## Rotazione Segreti

- JWT_SECRET: 90 giorni
- Database Password: 90 giorni
- Email Password: App-password specifica
- SSH Keys: Annualmente

## Se Segreto Compromesso

1. Rigenera segreto
2. Riavvia applicazione
3. Notifica team
4. Cambia password DB
5. Audit log

## Checklist

- [ ] `.env` nel `.gitignore`
- [ ] `.env.example` solo placeholder
- [ ] Nessun secret hardcodato
- [ ] Config usa variabili d'ambiente
- [ ] JWT_SECRET: 256+ bits
- [ ] Database password non default
- [ ] Application-local per sviluppo
- [ ] Application-prod configurato
- [ ] Logging senza segreti

---

La sicurezza è un processo continuo! 🔐

