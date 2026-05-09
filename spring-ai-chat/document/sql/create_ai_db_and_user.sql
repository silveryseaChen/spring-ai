-- Generated from src/main/resources/application.yml
-- Database: ai
-- User: ai_opr
-- Target: MySQL 8.x

-- 1) Create database (recommended charset/collation: utf8mb4)
CREATE DATABASE IF NOT EXISTS `ai`
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_0900_ai_ci;

-- 2) Create app user (localhost only; use '%' if remote access is required)
CREATE USER IF NOT EXISTS 'ai_opr'@'localhost'
  IDENTIFIED BY 'ai123123';

-- 3) Grant privileges on business database
GRANT ALL PRIVILEGES ON `ai`.* TO 'ai_opr'@'localhost';

-- 4) Refresh privileges (usually optional in MySQL 8, kept for compatibility)
FLUSH PRIVILEGES;

-- 5) Optional checks
SHOW DATABASES LIKE 'ai';
SHOW GRANTS FOR 'ai_opr'@'localhost';
