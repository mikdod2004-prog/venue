
CREATE TABLE utente (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    role VARCHAR(50) NOT NULL,
    password_hash VARCHAR(255)
);

CREATE TABLE lavoro(
  id SERIAL PRIMARY KEY,
  utente_id INT NOT NULL REFERENCES utente(id),
  descrizione TEXT NOT NULL
);



CREATE TABLE pagamento (
    id SERIAL PRIMARY KEY ,
    lavoro_id INT REFERENCES lavoro(id),
    prezzo NUMERIC(10,2) NOT NULL,
    data_creazione DATE DEFAULT localtimestamp
);
