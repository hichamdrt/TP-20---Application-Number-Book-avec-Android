-- Crée la base de données seulement si elle n'existe pas déjà.
CREATE DATABASE IF NOT EXISTS numberbook
-- Utilise utf8mb4 pour accepter les accents, symboles et caractères internationaux.
CHARACTER SET utf8mb4
-- Utilise une collation Unicode adaptée aux recherches et tris multilingues.
COLLATE utf8mb4_unicode_ci;

-- Sélectionne la base de données NumberBook pour les instructions suivantes.
USE numberbook;

-- Crée la table contact qui stocke les contacts synchronisés.
CREATE TABLE contact (
    -- Identifiant unique de chaque contact, généré automatiquement.
    id INT AUTO_INCREMENT PRIMARY KEY,
    -- Nom du contact, obligatoire, avec une longueur maximale de 150 caractères.
    name VARCHAR(150) NOT NULL,
    -- Numéro de téléphone du contact, obligatoire, avec une longueur maximale de 50 caractères.
    phone VARCHAR(50) NOT NULL,
    -- Source du contact, avec mobile comme valeur par défaut.
    source VARCHAR(50) DEFAULT 'mobile',
    -- Date de création, remplie automatiquement par MySQL.
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
-- Termine la définition de la table contact.
);
