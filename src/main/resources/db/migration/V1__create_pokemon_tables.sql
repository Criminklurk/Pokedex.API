-- ============================================================
-- V1: Esquema base de la Pokedex
-- Orden respetado por dependencias de llaves foraneas:
-- region, type, users (sin dependencias)
-- pokemon (depende de region)
-- pokemon_stats (depende de pokemon)
-- pokemon_type (depende de pokemon y type)
-- ============================================================

CREATE TABLE region (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description TEXT
);

CREATE TABLE type (
    id    BIGSERIAL PRIMARY KEY,
    name  VARCHAR(50) NOT NULL UNIQUE,
    color VARCHAR(20)
);

CREATE TABLE users (
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(100) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    name       VARCHAR(100),
    role       VARCHAR(20) NOT NULL DEFAULT 'TRAINER',
    enabled    BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE pokemon (
    id              BIGSERIAL PRIMARY KEY,
    national_number INTEGER NOT NULL UNIQUE,
    name            VARCHAR(100) NOT NULL,
    description     TEXT,
    image_url       VARCHAR(500),
    generation      INTEGER,
    has_mega        BOOLEAN NOT NULL DEFAULT FALSE,
    region_id       BIGINT REFERENCES region(id),
    created_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_pokemon_number ON pokemon(national_number);

CREATE TABLE pokemon_stats (
    id              BIGSERIAL PRIMARY KEY,
    pokemon_id      BIGINT NOT NULL UNIQUE REFERENCES pokemon(id) ON DELETE CASCADE,
    hp              INTEGER NOT NULL,
    attack          INTEGER NOT NULL,
    defense         INTEGER NOT NULL,
    special_attack  INTEGER NOT NULL,
    special_defense INTEGER NOT NULL,
    speed           INTEGER NOT NULL,
    total           INTEGER GENERATED ALWAYS AS
                        (hp + attack + defense + special_attack + special_defense + speed) STORED
);

CREATE TABLE pokemon_type (
    pokemon_id BIGINT NOT NULL REFERENCES pokemon(id) ON DELETE CASCADE,
    type_id    BIGINT NOT NULL REFERENCES type(id) ON DELETE CASCADE,
    PRIMARY KEY (pokemon_id, type_id)
);