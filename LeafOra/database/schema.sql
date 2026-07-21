-- ============================================
-- LeafOra - Database Schema
-- "Bring Nature Home"
-- ============================================

CREATE DATABASE IF NOT EXISTS leafora_db;
USE leafora_db;

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    user_id            INT AUTO_INCREMENT PRIMARY KEY,
    full_name          VARCHAR(100)  NOT NULL,
    email              VARCHAR(150)  NOT NULL,
    mobile             VARCHAR(10)   NOT NULL,
    password           VARCHAR(255)  NOT NULL,
    registration_date  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,

    UNIQUE KEY uk_email  (email),
    UNIQUE KEY uk_mobile (mobile)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- OTP Table (for Forgot Password flow)
CREATE TABLE IF NOT EXISTS otp_store (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    identifier  VARCHAR(150)  NOT NULL,
    otp         VARCHAR(6)    NOT NULL,
    created_at  TIMESTAMP     DEFAULT CURRENT_TIMESTAMP,
    expires_at  DATETIME      NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
