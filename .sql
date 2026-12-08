-- CAMPUS LOST AND FOUND SYSTEM
PRAGMA foreign_keys = OFF;

-- 1. DELETE OLD TABLES
DROP TABLE IF EXISTS reports;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS users;

PRAGMA foreign_keys = ON;

-- 2. CREATE USERS TABLE
CREATE TABLE users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash CHAR(64) NOT NULL,
    role TEXT NOT NULL CHECK(role IN ('student','admin'))
);

-- 3. CREATE CATEGORIES TABLE
CREATE TABLE categories (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- 4. CREATE REPORTS TABLE
CREATE TABLE reports (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER NOT NULL,
    category_id INTEGER NOT NULL,
    type TEXT NOT NULL CHECK(type IN ('Lost','Found')),
    item_name VARCHAR(100) NOT NULL,
    location VARCHAR(100) NOT NULL,
    description VARCHAR(1000) NOT NULL,
    status TEXT NOT NULL DEFAULT 'Pending'
        CHECK(status IN ('Pending','Approved','Handed Over')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- 5. INSERT USERS
INSERT INTO users (username,password_hash,role) VALUES
('student','703b0a3d6ad75b649a28adde7d83c6251da457549263bc7ff45ec709b0a8448b','student'),
('admin','240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9','admin');

-- 6. INSERT CATEGORIES
INSERT INTO categories (name) VALUES
('Electronics'),
('Wallet / ID'),
('Books'),
('Clothing'),
('Stationery'),
('Other');

-- 7. INSERT SAMPLE REPORTS
INSERT INTO reports
(user_id,category_id,type,item_name,location,description,status)
VALUES
(1,2,'Lost','Black Wallet',
'University Library',
'A black leather wallet containing some cards.',
'Approved'),

(1,3,'Found','Blue Notebook',
'Room 302',
'A blue notebook found on a classroom desk.',
'Approved'),

(1,2,'Lost','Student ID Card',
'University Cafeteria',
'Student ID card lost during lunch break.',
'Pending');

-- 8. SHOW ALL DATA
SELECT * FROM users;
SELECT * FROM categories;
SELECT * FROM reports;