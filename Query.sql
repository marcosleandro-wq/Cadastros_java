CREATE DATABASE seubanco;
CREATE TABLE usuarios (
                          id SERIAL PRIMARY KEY,
                          nome VARCHAR(100),
                          email VARCHAR(100)
);
SELECT * FROM usuarios;