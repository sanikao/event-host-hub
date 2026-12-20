PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS host_categories;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS reviews;
DROP TABLE IF EXISTS hosts;

CREATE TABLE hosts (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    full_name VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    languages VARCHAR(150) NOT NULL,
    specialization VARCHAR(150) NOT NULL,
    price_per_event DOUBLE NOT NULL,
    experience_years INTEGER NOT NULL,
    available INTEGER NOT NULL DEFAULT 1,
    average_rating DOUBLE NOT NULL DEFAULT 0.0
);

CREATE TABLE reviews (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    host_id INTEGER NOT NULL,
    author_name VARCHAR(120) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    rating INTEGER NOT NULL,
    comment TEXT NOT NULL,
    FOREIGN KEY (host_id) REFERENCES hosts(id) ON DELETE CASCADE
);

CREATE TABLE bookings (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    host_id INTEGER NOT NULL,
    client_name VARCHAR(120) NOT NULL,
    client_phone VARCHAR(50) NOT NULL,
    event_date VARCHAR(30) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    FOREIGN KEY (host_id) REFERENCES hosts(id) ON DELETE CASCADE
);

-- Категории мероприятий
CREATE TABLE categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE
);

-- Связующая таблица N:M: ведущий <-> категория
CREATE TABLE host_categories (
    host_id INTEGER NOT NULL,
    category_id INTEGER NOT NULL,
    PRIMARY KEY (host_id, category_id),
    FOREIGN KEY (host_id) REFERENCES hosts(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE CASCADE
);
