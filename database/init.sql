-- Table 1: Utilisateurs (Ingénieurs et Admins)
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL -- 'ROLE_ADMIN', 'ROLE_INGENIEUR'
);

-- Table 2: Grille des Tailles (Fiche Technique de référence)
CREATE TABLE size_grid (
    id SERIAL PRIMARY KEY,
    size_label VARCHAR(10) NOT NULL, -- '40', '42', 'M', 'L'
    min_waist_cm DOUBLE PRECISION NOT NULL, -- minimum tour de taille
    max_waist_cm DOUBLE PRECISION NOT NULL, -- maximum tour de taille
    min_length_cm DOUBLE PRECISION NOT NULL,
    max_length_cm DOUBLE PRECISION NOT NULL
);

-- Table 3: Historique des Analyses de l'AI w Contrôle de Qualité
CREATE TABLE measurements_history (
    id SERIAL PRIMARY KEY,
    image_url VARCHAR(255),
    detected_waist_cm DOUBLE PRECISION,
    detected_length_cm DOUBLE PRECISION,
    calculated_size VARCHAR(10),
    status VARCHAR(20), -- 'CONFORME' ou 'DEFAUT'
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertion de données de test pour la grille des tailles (Sartex Example)
INSERT INTO size_grid (size_label, min_waist_cm, max_waist_cm, min_length_cm, max_length_cm) VALUES
('40', 78.0, 82.0, 98.0, 102.0),
('42', 82.1, 86.0, 100.0, 104.0),
('44', 86.1, 90.0, 102.0, 106.0);