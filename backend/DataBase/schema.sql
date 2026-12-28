CREATE TABLE roles (
    id SERIAL PRIMARY KEY,
    name VARCHAR(30) UNIQUE NOT NULL
);

INSERT INTO roles (name) VALUES ('ADMIN'), ('EMPLOYEE'), ('PRISONER');


CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role_id INTEGER NOT NULL REFERENCES roles(id),
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE employers (
    id SERIAL PRIMARY KEY,
    user_id INTEGER UNIQUE NOT NULL REFERENCES users(id),
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    birthday DATE NOT NULL,
    position VARCHAR(50) NOT NULL,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE cell (
    id SERIAL PRIMARY KEY,
    number INT NOT NULL,
    pavilion VARCHAR(20) NOT NULL,
    floor INT NOT NULL,
    capacity INT NOT NULL,
    type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL,
    UNIQUE(number, pavilion),
    CHECK(capacity > 0),
    CHECK(floor >= 0),
    CHECK(type IN ('standard', 'isolation', 'special')),
    CHECK(status IN ('available', 'occupied', 'maintenance'))
);

CREATE TABLE prisoners (
    id SERIAL PRIMARY KEY,
    user_id INTEGER UNIQUE NOT NULL REFERENCES users(id),
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(50) NOT NULL,
    birthday DATE NOT NULL,
    admission_date DATE DEFAULT CURRENT_DATE,
    active BOOLEAN DEFAULT TRUE
);

CREATE TABLE cell_assignments (
    id SERIAL PRIMARY KEY,
    prisoner_id INTEGER NOT NULL REFERENCES prisoners(id),
    cell_id INTEGER NOT NULL REFERENCES cell(id),
    start_date DATE NOT NULL DEFAULT CURRENT_DATE,
    end_date DATE,
    CHECK(end_date IS NULL OR end_date >= start_date)
);

CREATE UNIQUE INDEX one_active_cell_per_prisoner
ON cell_assignments(prisoner_id)
WHERE end_date IS NULL;

CREATE TABLE crimes (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    default_sentence INT NOT NULL,
    CHECK(default_sentence >= 0)
);

CREATE TABLE prisoner_crimes (
    id SERIAL PRIMARY KEY,
    prisoner_id INTEGER NOT NULL REFERENCES prisoners(id),
    crime_id INTEGER NOT NULL REFERENCES crimes(id),
    crime_date DATE NOT NULL,
    description TEXT,
    recorded_by INTEGER REFERENCES employers(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE sentences (
    id SERIAL PRIMARY KEY,
    prisoner_id INTEGER NOT NULL REFERENCES prisoners(id),
    total_months INTEGER NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    status VARCHAR(20) DEFAULT 'active',
    CHECK(total_months >= 0),
    CHECK(end_date IS NULL OR end_date >= start_date),
    CHECK(status IN ('active', 'completed', 'suspended'))
);

CREATE TABLE inspections (
    id SERIAL PRIMARY KEY,
    cell_id INTEGER NOT NULL REFERENCES cell(id),
    employer_id INTEGER NOT NULL REFERENCES employers(id),
    inspection_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    notes TEXT,
    status VARCHAR(20) NOT NULL,
    CHECK(status IN ('completed', 'pending', 'failed'))
);


CREATE TABLE denunciations (
    id SERIAL PRIMARY KEY,
    reporter_id INTEGER REFERENCES prisoners(id),
    reported_prisoner_id INTEGER NOT NULL REFERENCES prisoners(id),
    description TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'pending',
    reviewed_by INTEGER REFERENCES employers(id),
    CHECK(status IN ('pending', 'reviewed', 'rejected'))
);

CREATE TABLE reports (
    id SERIAL PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    report_type VARCHAR(50) NOT NULL,
    generated_by INTEGER REFERENCES employers(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE audit_logs (
    id SERIAL PRIMARY KEY,
    user_id INTEGER REFERENCES users(id),
    action VARCHAR(100) NOT NULL,
    table_name VARCHAR(50),
    record_id INTEGER,
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
