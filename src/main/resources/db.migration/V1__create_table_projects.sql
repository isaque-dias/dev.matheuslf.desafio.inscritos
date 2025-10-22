CREATE TABLE projects(
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL CHECK (LENGTH(name) >= 3),
    description TEXT,
    start_date DATE NOT NULL,
    end_date DATE
);
