INSERT INTO roles (name) VALUES ('ADMIN'), ('EMPLOYEE'), ('PRISONER') ON CONFLICT (name) DO NOTHING;

INSERT INTO users (login, password, role_id) VALUES
('admin', 'chaslo', 1),
('pawel.kaminski', 'chaslo01', 3),
('michal.lewandowski', 'chaslo02', 3),
('krzysztof.zielinski', 'chaslo03', 3),
('marcin.szymanski', 'chaslo04', 3),
('lukasz.wozniak', 'chaslo05', 3),
('jakub.dabrowski', 'chaslo06', 3),
('dawid.kozlowski', 'chaslo07', 3),
('robert.jankowski', 'chaslo08', 3),
('andrzej.mazur', 'chaslo09', 3),
('grzegorz.krawczyk', 'chaslo10', 3),
('sebastian.piotrowski', 'chaslo11', 3),
('daniel.grabowski', 'chaslo12', 3),
('filip.nowicki', 'chaslo13', 3),
('mateusz.pawlak', 'chaslo14', 3),
('artur.michalski', 'chaslo15', 3),
('jakub.misiak', 'chaslo16', 3),
('damian.adamczyk', 'chaslo17', 3),
('jan.kaczmarek', 'chaslo18', 2),
('anna.wieczorek', 'chaslo19', 2),
('pawel.zalewski', 'chaslo20', 2);

INSERT INTO employers(user_id, name, surname, birthday, position)VALUES
(1, 'Kacper', 'Doszna', '2006-03-28', 'Administrator'),
(2, 'Jan', 'Kaczmarek', '1980-05-14', 'Guard'),
(3, 'Anna', 'Wieczorek', '1992-09-23', 'Guard'),
(4, 'Pawel', 'Zalewski', '1987-12-08', 'Guard');

INSERT INTO prisoners(user_id, name, surname, birthday) VALUES
(5, 'Pawel', 'Kaminski', '1988-09-30'),
(6, 'Michal', 'Lewandowski', '1979-04-14'),
(7, 'Krzysztof', 'Zielinski', '1992-06-21'),
(8, 'Marcin', 'Szymanski', '1986-12-09'),
(9, 'Lukasz', 'Wozniak', '1993-02-17'),
(10, 'Jakub', 'Dabrowski', '1981-08-26'),
(11, 'Dawid', 'Kozlowski', '1997-05-11'),
(12, 'Robert', 'Jankowski', '1978-10-03'),
(13, 'Andrzej', 'Mazur', '1989-03-28'),
(14, 'Grzegorz', 'Krawczyk', '1984-07-16'),
(15, 'Sebastian', 'Piotrowski', '1991-11-22'),
(16, 'Daniel', 'Grabowski', '1994-01-07'),
(17, 'Filip', 'Nowicki', '1987-06-19'),
(18, 'Mateusz', 'Pawlak', '1980-09-13'),
(19, 'Artur', 'Michalski', '1996-04-25'),
(20, 'Jakub', 'Misiak', '2005-01-21'),
(21, 'Damian', 'Adamczyk', '1983-12-02');

INSERT INTO cell (number, pavilion, floor, capacity, type, status) VALUES
(101, 'A', 1, 4, 'standard', 'occupied'),
(102, 'A', 1, 4, 'standard', 'occupied'),
(103, 'A', 1, 3, 'standard', 'occupied'),
(201, 'B', 2, 4, 'standard', 'occupied'),
(202, 'B', 2, 3, 'standard', 'occupied'),
(203, 'B', 2, 4, 'isolation', 'occupied');

INSERT INTO cell_assignments(prisoner_id, cell_id, start_date) VALUES
(1, 1, CURRENT_DATE - 100),
(2, 1, CURRENT_DATE - 90),
(3, 1, CURRENT_DATE - 80),
(4, 1, CURRENT_DATE - 70),
(5, 2, CURRENT_DATE - 60),
(6, 2, CURRENT_DATE - 50),
(7, 2, CURRENT_DATE - 40),
(8, 3, CURRENT_DATE - 30),
(9, 3, CURRENT_DATE - 25),
(10, 3, CURRENT_DATE - 20),
(11, 4, CURRENT_DATE - 100),
(12, 4, CURRENT_DATE - 90),
(13, 4, CURRENT_DATE - 80),
(14, 4, CURRENT_DATE - 70),
(15, 5, CURRENT_DATE - 60),
(16, 5, CURRENT_DATE - 50),
(17, 5, CURRENT_DATE - 40);

INSERT INTO crimes (name, description, default_sentence) VALUES
('Kradziez', 'Przykladowe przewinienie', 12),
('Oszustwo', 'Przykladowe przewinienie', 24),
('Napad', 'Przykladowe przewinienie', 48),
('Wandalizm', 'Przykladowe przewinienie', 6),
('Przemyt', 'Przykladowe przewinienie', 36),
('Naruszenie regulaminu', 'Przykladowe przewinienie', 3),
('Bunt', 'Przykladowe przewinienie', 60);

INSERT INTO prisoner_crimes(prisoner_id, crime_id, crime_date, description, recorded_by) VALUES
(1, 1, CURRENT_DATE - 120, 'Kradziez', 2),
(2, 3, CURRENT_DATE - 200, 'Napad', 3),
(3, 2, CURRENT_DATE - 150, 'Oszustwo', 2),
(4, 4, CURRENT_DATE - 80, 'Wandalizm', 4),
(5, 6, CURRENT_DATE - 60, 'Naruszenie regulaminu', 2),
(6, 3, CURRENT_DATE - 300, 'Napad', 3),
(7, 1, CURRENT_DATE - 40, 'Kradziez', 4),
(8, 5, CURRENT_DATE - 180, 'Przemyt', 2),
(9, 2, CURRENT_DATE - 100, 'Oszustwo', 3),
(10, 3, CURRENT_DATE - 250, 'Napad', 4),
(11, 4, CURRENT_DATE - 90, 'Wandalizm', 2),
(12, 1, CURRENT_DATE - 60, 'Kradziez', 3),
(13, 2, CURRENT_DATE - 140, 'Oszustwo', 4),
(14, 5, CURRENT_DATE - 220, 'Przemyt', 2),
(15, 6, CURRENT_DATE - 50, 'Naruszenie regulaminu', 3),
(16, 7, CURRENT_DATE - 400, 'Bunt', 4),
(17, 1, CURRENT_DATE - 100, 'Kradziez', 2);

INSERT INTO sentences (prisoner_id, total_months, start_date, status) VALUES
(1, 48, CURRENT_DATE - 100, 'active'),
(2, 120, CURRENT_DATE - 90, 'active'),
(3, 72, CURRENT_DATE - 80, 'active'),
(4, 36, CURRENT_DATE - 70, 'active'),
(5, 24, CURRENT_DATE - 60, 'active'),
(6, 84, CURRENT_DATE - 50, 'active'),
(7, 12, CURRENT_DATE - 40, 'active'),
(8, 144, CURRENT_DATE - 100, 'active'),
(9, 60, CURRENT_DATE - 90, 'active'),
(10, 108, CURRENT_DATE - 80, 'active'),
(11, 48, CURRENT_DATE - 70, 'active'),
(12, 24, CURRENT_DATE - 60, 'active'),
(13, 72, CURRENT_DATE - 50, 'active'),
(14, 132, CURRENT_DATE - 40, 'active'),
(15, 36, CURRENT_DATE - 30, 'active'),
(16, 1440, CURRENT_DATE - 20, 'active'),
(17, 96, CURRENT_DATE - 10, 'active');

INSERT INTO inspections (cell_id, employer_id, inspection_date, notes, status) VALUES
(1, 2, CURRENT_DATE + TIME '08:00', 'Kontrola poranna', 'completed'),
(2, 3, CURRENT_DATE + TIME '09:00', 'Kontrola poranna', 'pending'),
(3, 4, CURRENT_DATE + TIME '10:00', 'Sprawdzenie stanu celi', 'pending'),
(4, 2, CURRENT_DATE + TIME '11:00', 'Kontrola standardowa', 'completed'),
(5, 3, CURRENT_DATE + TIME '12:00', 'Kontrola standardowa', 'pending'),
(6, 4, CURRENT_DATE + TIME '13:00', 'Kontrola celi izolacyjnej', 'pending');

INSERT INTO denunciations (reporter_id, reported_prisoner_id, description, status, reviewed_by) VALUES
(1, 2, 'Podejrzenie naruszenia regulaminu.', 'pending', NULL),
(3, 4, 'Zgloszenie podejrzanego zachowania.', 'reviewed', 2),
(5, 6, 'Podejrzenie posiadania niedozwolonych przedmiotow.', 'pending', NULL),
(7, 8, 'Zgloszenie dotyczace konfliktu.', 'rejected', 3),
(9, 10, 'Podejrzenie naruszenia zasad.', 'pending', NULL);

INSERT INTO reports (title, description, report_type, generated_by) VALUES
('Raport dzienny', 'Podsumowanie dzialalnosci zakladu.', 'daily', 1),
('Raport wiezniow', 'Zestawienie aktualnych wiezniow.', 'prisoners', 2),
('Raport cel', 'Zestawienie oblozenia cel.', 'cells', 3),
('Raport kontroli', 'Historia przeprowadzonych kontroli.', 'inspections', 4);

INSERT INTO audit_logs (user_id, action, table_name, record_id, details) VALUES
(1, 'CREATE', 'prisoners', 1, 'Dodano wieznia'),
(2, 'CREATE', 'inspections', 1, 'Utworzono kontrole'),
(3, 'UPDATE', 'denunciations', 2, 'Zmieniono status donosu'),
(1, 'CREATE', 'reports', 1, 'Wygenerowano raport');
