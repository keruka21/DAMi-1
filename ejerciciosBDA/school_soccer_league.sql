DROP DATABASE school_soccer_league;
CREATE DATABASE IF NOT EXISTS school_soccer_league;
USE school_soccer_league;

CREATE TABLE team (
    team_id INT AUTO_INCREMENT PRIMARY KEY,
    team_name VARCHAR(80) NOT NULL UNIQUE,
    stadium VARCHAR(100) NOT NULL,
    capacity INT NOT NULL DEFAULT 2000 CHECK (capacity > 100),
    fund_year INT CHECK (fund_year BETWEEN 1850 AND 2050),
    city VARCHAR(80) NOT NULL
);

CREATE TABLE player (
    player_id INT AUTO_INCREMENT PRIMARY KEY,
    player_name VARCHAR(80) NOT NULL UNIQUE,
    birthdate DATE NOT NULL,
    team_id INT NOT NULL,
    FOREIGN KEY (team_id) REFERENCES team (team_id)
);

CREATE TABLE match_game (
    home_team_id INT NOT NULL,
    away_team_id INT NOT NULL,
    match_date DATE NOT NULL,
    home_goals INT NOT NULL DEFAULT 0 CHECK (home_goals >= 0),
    away_goals INT NOT NULL DEFAULT 0 CHECK (away_goals >= 0),
    observations VARCHAR(200),
    PRIMARY KEY (home_team_id, away_team_id),
    FOREIGN KEY (home_team_id) REFERENCES team (team_id),
    FOREIGN KEY (away_team_id) REFERENCES team (team_id),
    CHECK (home_team_id <> away_team_id)
);

CREATE TABLE goal (
    home_team_id INT NOT NULL,
    away_team_id INT NOT NULL,
    minute INT NOT NULL CHECK (minute BETWEEN 0 AND 130),
    description VARCHAR(150),
    player_id INT NOT NULL,
    PRIMARY KEY (home_team_id, away_team_id, minute),
    FOREIGN KEY (home_team_id, away_team_id)
        REFERENCES match_game (home_team_id, away_team_id),
    FOREIGN KEY (player_id) REFERENCES player (player_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

INSERT INTO team (team_name, stadium, capacity, fund_year, city)
VALUES
	("Retortillo", "Los Pinares", 1200, 1960, "Retortillo"),
	("Villa F.C", "San Isidro", 3500, 1970, "Villa"),
    ("Athletic Formeñosa", "La Huerta", 350, 1963, "formeñosa"),
    ("Valdeajos", "Municipal de Valdeajos", 2100, 1962, "Valdeajos")
;

INSERT INTO player (player_name, birthdate, team_id)
VALUES
    ('Alberto', '1985-03-12', 1),
    ('Diego', '1990-04-13', 1),
    ('José', '1991-02-02', 1),
    ('Díez Crespo', '1987-05-01', 1),
    ('Avellaneda', '1990-02-25', 1),
    ('Julianillo', '1996-05-30', 1),
    ('Redondela', '1993-11-18', 1),
    ('Casero', '1994-12-03', 1),
    ('Quirós', '1995-11-17', 1),
    ('Fonseca', '1991-03-18', 1),
    ('Lucín', '1993-07-12', 1),
    ('Pacheco', '1995-11-12', 2),
    ('Pablillo', '1998-01-02', 2),
    ('Sandrelli', '1999-07-08', 2),
    ('Caramiñán', '1995-03-12', 2),
    ('Sondíez', '2000-01-31', 2),
    ('Carrasco', '1996-09-19', 2),
    ('Rodríguez', '1995-06-07', 2),
    ('Mercena', '1996-11-28', 2),
    ('Frasco', '1997-07-12', 2),
    ('Carmona', '2000-05-31', 2),
    ('Velazquez', '1993-12-02', 2);

INSERT INTO match_game (home_team_id, away_team_id, match_date, home_goals, away_goals, observations)
VALUES
    (1, 2, '2018-05-10', 1, 2, 'Se aplazó al día siguiente'),
    (1, 3, '2018-05-17', 2, 0, NULL),
    (2, 4, '2018-05-17', 4, 2, NULL),
    (3, 2, '2018-05-25', 0, 2, NULL),
    (3, 4, '2018-05-10', 0, 0, NULL),
    (4, 1, '2018-05-25', 2, 2, NULL);
    
INSERT INTO goal (home_team_id, away_team_id, minute, description, player_id)
VALUES
    (1, 2, 9, 'Golazo de cabeza', 1),
    (1, 2, 60, 'Carambola', 16),
    (1, 2, 87, 'Zurdazo impresionantes', 12),
    (1, 3, 28, 'De penalti', 1),
    (1, 3, 57, 'De falta', 1),
    (2, 4, 17, 'Gran combinación', 12),
    (2, 4, 21, 'De falta', 12),
    -- (2, 4, 75, 'Desde el medio campo', 34),
    -- (2, 4, 78, 'Centro chut', 35),
    (2, 4, 82, 'De penalti', 14),
    (2, 4, 89, 'De penalti', 12),
    -- (4, 1, 67, 'En propia puerta', 34),
    -- (4, 1, 68, 'Regate impresionante y marca', 36),
    (3, 2, 27, 'De falta', 12),
    (4, 1, 83, 'Cabezazo desde el borde del area pequeña', 1),
    (4, 1, 88, 'De penalti', 1),
    (3, 2, 78, 'De cabeza', 16);

SELECT * FROM goal;
SELECT * FROM player;
DELETE FROM player WHERE player_id = 1;
UPDATE  player SET player_id = 30 WHERE player_id = 12;
