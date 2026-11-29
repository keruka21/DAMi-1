CREATE DATABASE school_soccer_league
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_es_0900_as_ci;

USE school_soccer_league;

CREATE TABLE team (
    team_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL UNIQUE,
    stadium VARCHAR(100) NOT NULL,
    capacity INT NOT NULL DEFAULT 2000 CHECK (capacity > 100),
    fund_year INT CHECK (fund_year BETWEEN 1850 AND 2050),
    city VARCHAR(80) NOT NULL
);

CREATE TABLE player (
    player_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(80) NOT NULL UNIQUE,
    birthdate DATE NOT NULL,
    team_id INT NOT NULL,
    CONSTRAINT fk_player_team
        FOREIGN KEY (team_id) REFERENCES team (team_id)
);

CREATE TABLE match_game (
    home_team_id INT NOT NULL,
    away_team_id INT NOT NULL,
    date DATE NOT NULL,
    home_goals INT NOT NULL DEFAULT 0 CHECK (home_goals >= 0),
    away_goals INT NOT NULL DEFAULT 0 CHECK (away_goals >= 0),
    observations VARCHAR(200),
    PRIMARY KEY (home_team_id, away_team_id),
    CONSTRAINT fk_match_home_team
        FOREIGN KEY (home_team_id) REFERENCES team (team_id),
    CONSTRAINT fk_match_away_team
        FOREIGN KEY (away_team_id) REFERENCES team (team_id),
    CONSTRAINT chk_different_teams
        CHECK (home_team_id <> away_team_id)
);

CREATE TABLE goal (
    home_team_id INT NOT NULL,
    away_team_id INT NOT NULL,
    minute INT NOT NULL CHECK (minute BETWEEN 0 AND 130),
    description VARCHAR(150),
    player_id INT NOT NULL,
    PRIMARY KEY (home_team_id, away_team_id, minute),
    CONSTRAINT fk_goal_match
        FOREIGN KEY (home_team_id, away_team_id)
        REFERENCES match_game (home_team_id, away_team_id),
    CONSTRAINT fk_goal_player
        FOREIGN KEY (player_id) REFERENCES player (player_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);
