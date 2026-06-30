
-- TABLES
-- Teams
CREATE TABLE teams (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

-- Players
CREATE TABLE players (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    birth_date DATE,
    nationality VARCHAR(50),
    height_cm INTEGER,
    weight_kg INTEGER,
    foot VARCHAR(10),
    position VARCHAR(50),
    current_team_id INTEGER REFERENCES teams(id)
);

--Tranfer History
CREATE TABLE transfers (
    id SERIAL PRIMARY KEY,
    player_id INTEGER REFERENCES players(id),
    from_team_id INTEGER REFERENCES teams(id),
    to_team_id INTEGER REFERENCES teams(id),
    transfer_fee INTEGER
);

--Contracts
CREATE TABLE contracts (
  id SERIAL PRIMARY KEY,
  player_id INTEGER REFERENCES players(id),
  team_id INTEGER REFERENCES teams(id),
  salary_million NUMERIC(5,2),
  contract_start DATE,
  contract_end DATE
);

--Attributes
CREATE TABLE player_attributes (
    id SERIAL PRIMARY KEY,
    player_id INTEGER REFERENCES players(id) ON DELETE CASCADE,
    speed INTEGER,
    stamina INTEGER,
    shooting INTEGER,
    passing INTEGER,
    dribbling INTEGER,
    defending INTEGER,
    goalkeeping INTEGER,
    updated_at DATE
);

--scouting_reports
CREATE TABLE scouting_reports (
  id SERIAL PRIMARY KEY,
  player_id INTEGER REFERENCES players(id),
  report_date DATE,
  scout_name VARCHAR(100),
  notes TEXT,
  recommendation VARCHAR(20) 
);

-- SAMPLE DATA

-- Teams
INSERT INTO teams (name) VALUES
('Real Madrid'),        
('Manchester City'),    
('FC Barcelona'),       
('Bayern Munich'),      
('Liverpool');   

-- Players
INSERT INTO players (name, birth_date, nationality, height_cm, weight_kg, foot, position, current_team_id) VALUES
('Kylian Mbappé', '1998-12-20', 'France', 178, 73, 'Right', 'Forward', 1),
('Erling Haaland', '2000-07-21', 'Norway', 194, 88, 'Left', 'Forward', 2),
('Jude Bellingham', '2003-06-29', 'England', 186, 75, 'Right', 'Midfielder', 1),
('Pedri', '2002-11-25', 'Spain', 174, 61, 'Right', 'Midfielder', 3),
('Robert Lewandowski', '1988-08-21', 'Poland', 185, 81, 'Right', 'Forward', 3),
('Kevin De Bruyne', '1991-06-28', 'Belgium', 181, 70, 'Right', 'Midfielder', 2),
('Virgil van Dijk', '1991-07-08', 'Netherlands', 193, 92, 'Right', 'Defender', 5),
('Vinícius Júnior', '2000-07-12', 'Brazil', 176, 73, 'Right', 'Forward', 1),
('Joshua Kimmich', '1995-02-08', 'Germany', 177, 75, 'Right', 'Midfielder', 4),
('Gavi', '2004-08-05', 'Spain', 173, 70, 'Right', 'Midfielder', 3),
('João Cancelo', '1994-05-27', 'Portugal', 182, 74, 'Right', 'Defender', 4),
('Mohamed Salah', '1992-06-15', 'Egypt', 175, 71, 'Left', 'Forward', 5),
('Alphonso Davies', '2000-11-02', 'Canada', 183, 75, 'Left', 'Defender', 4),
('Rodri', '1996-06-22', 'Spain', 191, 82, 'Right', 'Midfielder', 2),
('Trent Alexander-Arnold', '1998-10-07', 'England', 180, 69, 'Right', 'Defender', 5);

-- Transfers
INSERT INTO transfers (player_id, from_team_id, to_team_id, transfer_fee) VALUES
(1, 1, 2, 180000000),   
(2, 2, 1, 150000000),   
(3, 4, 1, 103000000),    
(5, 4, 3, 45000000),     
(7, 4, 5, 84000000),    
(8, 2, 1, 45000000),   
(9, 4, 4, 42000000),     
(10, 3, 3, 0),         --(ακαδημία)
(11, 2, 4, 65000000),    
(12, 5, 5, 42000000),   
(13, 5, 4, 11000000),    
(14, 2, 2, 62000000),    
(15, 5, 5, 0);         --(ακαδημία)

-- Constracts
INSERT INTO contracts (player_id, team_id, salary_million, contract_start, contract_end) VALUES
(1, 1, 25.00, '2023-07-01', '2027-06-30'),
(2, 2, 22.00, '2022-08-01', '2026-06-30'),
(3, 1, 18.50, '2023-07-01', '2029-06-30'),
(4, 3, 5.00, '2021-01-01', '2026-06-30'),
(5, 3, 15.00, '2022-07-01', '2025-06-30');

-- Attributes
INSERT INTO player_attributes (player_id, pace, shooting, passing, dribbling, defending, physicality) VALUES
(1, 97, 89, 82, 92, 38, 75),
(2, 90, 93, 72, 80, 45, 90),
(3, 82, 80, 84, 85, 65, 78),
(4, 88, 75, 79, 86, 60, 65),
(5, 80, 92, 76, 82, 42, 85),
(6, 76, 85, 91, 87, 70, 72),
(7, 75, 60, 70, 64, 90, 88),
(8, 96, 80, 75, 94, 30, 70),
(9, 78, 70, 85, 84, 80, 75),
(10, 84, 65, 72, 85, 65, 68);

--Reports
INSERT INTO scouting_reports (player_id, report_date, scout_name, notes, recommendation) VALUES
(1, '2024-10-15', 'A. Scoutman', 'Exceptional pace and finishing. World class.', 'Buy'),
(2, '2024-09-12', 'J. Analyst', 'Very physical striker. Can improve passing.', 'Buy'),
(3, '2024-08-01', 'L. Scout', 'Young and versatile. Huge potential.', 'Buy'),
(5, '2024-10-20', 'F. Coach', 'Veteran with great instincts. Not future-proof.', 'Watch'),
(7, '2024-07-15', 'M. Scout', 'Excellent defender. Lacks pace.', 'Buy'),
(10, '2024-09-01', 'T. Analyst', 'Top tier midfielder. Needs more consistency.', 'Watch'),
(12, '2024-10-10', 'Z. Scout', 'Good winger. Questionable attitude.', 'Avoid');


-- VIEWS
-- Full Profile
CREATE VIEW player_full_profile AS
SELECT
  p.id,
  p.name,
  p.birth_date,
  p.nationality,
  p.height_cm,
  p.weight_kg,
  p.foot,
  p.position,
  t.name AS team_name
FROM players p
LEFT JOIN teams t ON p.current_team_id = t.id;

--Height/Position
CREATE VIEW player_per_position_average_height AS
SELECT
  position,
  ROUND(AVG(height_cm), 2) AS avg_height
FROM players
GROUP BY position;

--Transfers above 50000000
CREATE VIEW top_transfers AS
SELECT
  tr.id,
  tr.player_id,
  p.name AS player_name,
  tr.transfer_fee,
  from_team.name AS from_team_name,
  to_team.name AS to_team_name
FROM transfers tr
JOIN players p ON tr.player_id = p.id
JOIN teams from_team ON tr.from_team_id = from_team.id
JOIN teams to_team ON tr.to_team_id = to_team.id
WHERE tr.transfer_fee > 50000000;