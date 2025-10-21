CREATE DATABASE IF NOT EXISTS filemanager_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE filemanager_db;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(255) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);