-- Lost & Found Management System Database Setup
-- Run this in MySQL Workbench

-- 1. Create the Database
CREATE DATABASE IF NOT EXISTS lost_and_found;
USE lost_and_found;

-- 2. Create Users Table (Matches Java Entity)
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) DEFAULT 'User'
);

-- 3. Create Lost Items Table
CREATE TABLE IF NOT EXISTS lost_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    date_lost DATE,
    description TEXT,
    image_path VARCHAR(255),
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 4. Create Found Items Table
CREATE TABLE IF NOT EXISTS found_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    date_found DATE,
    description TEXT,
    image_path VARCHAR(255),
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- 5. Create Claims Table
CREATE TABLE IF NOT EXISTS claims (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    lost_item_id BIGINT,
    found_item_id BIGINT,
    status VARCHAR(50) DEFAULT 'Pending',
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (lost_item_id) REFERENCES lost_items(id),
    FOREIGN KEY (found_item_id) REFERENCES found_items(id)
);

-- 6. Insert Sample Admin
INSERT IGNORE INTO users (email, name, password, role) VALUES ('admin@college.edu', 'Admin System', 'admin123', 'Admin');
INSERT IGNORE INTO users (email, name, password, role) VALUES ('student@college.edu', 'Student One', 'student123', 'User');

-- 7. Verification Query
SELECT * FROM users;
