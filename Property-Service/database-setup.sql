-- =====================================================
-- PostgreSQL Database Setup for Property Service
-- =====================================================
-- Run this script in your PostgreSQL client (pgAdmin, DBeaver, etc.)

-- Create Database
CREATE DATABASE property_db;

-- Connect to the database (in pgAdmin, manually connect to property_db after creation)\c property_db;
\c property_db;

-- The application will auto-create tables using Hibernate with ddl-auto=update
-- This is just for initial database creation

-- Optional: Create a separate user for the application (recommended for production)
-- CREATE USER property_user WITH PASSWORD 'your_secure_password';
-- GRANT ALL PRIVILEGES ON DATABASE property_db TO property_user;
-- GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO property_user;
-- GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO property_user;

-- Verify database creation
SELECT datname FROM pg_database WHERE datname = 'property_db';
