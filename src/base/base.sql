-- =============================================
-- BASE DE DONNÉES : Gestion de Parc Informatique
-- =============================================

DROP DATABASE IF EXISTS ordinateur;
CREATE DATABASE ordinateur;
\c ordinateur;

DROP TABLE IF EXISTS ordinateurEtat CASCADE;
DROP TABLE IF EXISTS ordinateur CASCADE;
DROP TABLE IF EXISTS modele CASCADE;
DROP TABLE IF EXISTS marque CASCADE;
DROP TABLE IF EXISTS utilisateur CASCADE;
DROP TABLE IF EXISTS etat CASCADE;
DROP TABLE IF EXISTS panne CASCADE;

CREATE TABLE marque(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50)
);

CREATE TABLE modele(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50),
    marque_id INT,
    FOREIGN KEY (marque_id) REFERENCES marque(id)
);

CREATE TABLE ordinateur(
    id SERIAL PRIMARY KEY,
    modele INT,
    ram INT,
    processeur VARCHAR(50),
    disque_dur INT,
    FOREIGN KEY (modele) REFERENCES modele(id)
);

CREATE TABLE utilisateur(
    id SERIAL PRIMARY KEY,
    login VARCHAR(50),
    pwd VARCHAR(50),
    role VARCHAR(50)
);

CREATE TABLE etat(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50)
);

CREATE TABLE panne(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50)
);

CREATE TABLE ordinateurEtat(
    id SERIAL PRIMARY KEY,
    id_ordi INT,
    etat INT,
    date DATE,
    observation VARCHAR(50),
    panne INT,
    FOREIGN KEY (id_ordi) REFERENCES ordinateur(id),
    FOREIGN KEY (etat) REFERENCES etat(id),
    FOREIGN KEY (panne) REFERENCES panne(id)
);

INSERT INTO marque (libelle) VALUES 
('dell'), ('HP'), ('Lenovo'), ('HP'), ('DELL'), ('Dell'), ('Lenovo'), ('Acer');

INSERT INTO modele (libelle, marque_id) VALUES 
('optiplex', 1), 
('prodesk', 2), 
('ThinkCentre', 3), 
('Probook', 4), 
('Latitude', 5), 
('Precision', 6), 
('Thinkcentre', 7), 
('Venton', 8);

INSERT INTO ordinateur (modele, ram, processeur, disque_dur) VALUES 
(1, 16, 'Intel Core i7', 512),
(2, 8, 'Intel Core i7', 256),
(3, 8, 'Intel Core i5', 512),
(4, 16, 'Intel Core i9', 512),
(5, 16, 'Intel Core i5', 512),
(6, 16, 'Intel Core i7', 256),
(7, 8, 'Intel Core i9', 256),
(8, 8, 'Intel Core i7', 256);

INSERT INTO utilisateur (login, pwd, role) VALUES ('admin', 'admin', 'admin');

INSERT INTO etat (libelle) VALUES ('Fonctionnelle'), ('Casser');

INSERT INTO panne (libelle) VALUES ('disque dur'), ('carte mere'), ('alimentation');

INSERT INTO ordinateurEtat (id_ordi, etat, date, observation, panne) VALUES 
(1, 1, '2026-07-21', 'nety tsara', NULL),
(1, 2, '2026-07-22', 'tsy nandeha tampoka', 3),
(1, 1, '2026-07-23', 'zao vao nety', NULL),
(2, 1, '2026-07-22', 'milamina', NULL),
(2, 2, '2026-07-23', 'tsy milamina', 1),
(3, 2, '2026-07-21', 'tsy nandeha', 1),
(3, 1, '2026-07-22', 'nandeha', NULL),
(3, 2, '2026-07-23', 'tsy nandeha', 2),
(4, 1, '2026-07-23', 'tsy misy kianina', NULL),
(5, 1, '2026-07-21', 'mandeha tsara', NULL),
(5, 2, '2026-07-23', 'tsy hayhoeahoana', 3),
(6, 2, '2026-07-23', 'tsy mety velona mihintsy', 1),
(7, 1, '2026-07-21', 'nandeha', NULL),
(7, 2, '2026-07-23', 'maty tampoka', 2),
(8, 1, '2026-07-23', 'milamina tsar', NULL);

SELECT 'Marques' AS Table, COUNT(*) AS Nb FROM marque
UNION ALL SELECT 'Modeles', COUNT(*) FROM modele
UNION ALL SELECT 'Ordinateurs', COUNT(*) FROM ordinateur
UNION ALL SELECT 'Etats', COUNT(*) FROM etat
UNION ALL SELECT 'Pannes', COUNT(*) FROM panne
UNION ALL SELECT 'Historique', COUNT(*) FROM ordinateurEtat
UNION ALL SELECT 'Utilisateurs', COUNT(*) FROM utilisateur;