CREATE TABLE cell(
    id SERIAL PRIMARY KEY,
    number INT NOT NULL,
    pavilion VARCHAR(20) NOT NULL,
    floor  INT NOT NULL,
    capacity INT NOT NULL,
    type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL
);

CREATE TABLE employers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    birthday DATE NOT NULL,
    login VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE prisoners (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(30) NOT NULL,
    birthday DATE NOT NULL,
    judgement INTEGER,
    login VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    cell_id INTEGER REFERENCES cell(id)
);

INSERT INTO cell (number, pavilion, floor, capacity, type, status) VALUES
(101, 'A', 1, 4, 'standard', 'occupied'),
(102, 'A', 1, 4, 'standard', 'occupied'),
(103, 'A', 1, 3, 'standard', 'occupied'),
(201, 'B', 2, 4, 'standard', 'occupied'),
(202, 'B', 2, 3, 'standard', 'occupied'),
(203, 'B', 2, 4, 'isolation', 'occupied');

INSERT INTO employers (name, surname, birthday, login, password, active) VALUES
('Jan', 'Kaczmarek', '1980-05-14', 'jan.kaczmarek', 'GuardPass01', TRUE),
('Anna', 'Wieczorek', '1992-09-23', 'anna.wieczorek', 'GuardPass02', TRUE),
('Pawel', 'Zalewski', '1987-12-08', 'pawel.zalewski', 'GuardPass03', TRUE);

INSERT INTO prisoners (name, surname, birthday, judgement, login, password, cell_id) VALUES
('Pawel', 'Kaminski', '1988-09-30', 4, 'pawel.kaminski', 'TestPass05', 2),
('Michal', 'Lewandowski', '1979-04-14', 10, 'michal.lewandowski', 'TestPass06', 2),
('Krzysztof', 'Zielinski', '1992-06-21', 6, 'krzysztof.zielinski', 'TestPass07', 2),
('Marcin', 'Szymanski', '1986-12-09', 3, 'marcin.szymanski', 'TestPass08', 2),
('Lukasz', 'Wozniak', '1993-02-17', 2, 'lukasz.wozniak', 'TestPass09', 3),
('Jakub', 'Dabrowski', '1981-08-26', 7, 'jakub.dabrowski', 'TestPass10', 3),
('Dawid', 'Kozlowski', '1997-05-11', 1, 'dawid.kozlowski', 'TestPass11', 3),
('Robert', 'Jankowski', '1978-10-03', 12, 'robert.jankowski', 'TestPass12', 4),
('Andrzej', 'Mazur', '1989-03-28', 5, 'andrzej.mazur', 'TestPass13', 4),
('Grzegorz', 'Krawczyk', '1984-07-16', 9, 'grzegorz.krawczyk', 'TestPass14', 4),
('Sebastian', 'Piotrowski', '1991-11-22', 4, 'sebastian.piotrowski', 'TestPass15', 4),
('Daniel', 'Grabowski', '1994-01-07', 2, 'daniel.grabowski', 'TestPass16', 5),
('Filip', 'Nowicki', '1987-06-19', 6, 'filip.nowicki', 'TestPass17', 5),
('Mateusz', 'Pawlak', '1980-09-13', 11, 'mateusz.pawlak', 'TestPass18', 5),
('Artur', 'Michalski', '1996-04-25', 3, 'artur.michalski', 'TestPass19', 6),
('Jakub', 'Misiak', '2005-01-21', 120, 'jakub.misiak', 'TestPass19', 6),
('Damian', 'Adamczyk', '1983-12-02', 8, 'damian.adamczyk', 'TestPass20', 6);