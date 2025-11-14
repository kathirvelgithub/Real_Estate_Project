-- Agent Service Database Setup Script
-- Run this in pgAdmin or PostgreSQL command line

-- Create the agent database
CREATE DATABASE agent_db;

-- Connect to the database and create the user if needed
-- \c agent_db;

-- Create agent table (optional - Hibernate will create it automatically)
-- This is just for reference
/*
CREATE TABLE IF NOT EXISTS agent (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(20),
    license_number VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) DEFAULT 'AGENT',
    specialization VARCHAR(255),
    experience_years INTEGER,
    commission_rate DECIMAL(5,4),
    agency_name VARCHAR(255),
    office_address TEXT,
    bio TEXT,
    profile_image_url VARCHAR(500),
    website_url VARCHAR(500),
    linkedin_url VARCHAR(500),
    facebook_url VARCHAR(500),
    twitter_url VARCHAR(500),
    instagram_url VARCHAR(500),
    languages_spoken VARCHAR(500),
    certifications TEXT,
    awards TEXT,
    service_areas TEXT,
    is_active BOOLEAN DEFAULT true,
    is_verified BOOLEAN DEFAULT false,
    rating DECIMAL(3,2),
    total_reviews INTEGER DEFAULT 0,
    total_sales INTEGER DEFAULT 0,
    total_listings INTEGER DEFAULT 0,
    joined_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login_date TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
*/

-- Grant permissions (if using a specific user)
-- GRANT ALL PRIVILEGES ON DATABASE agent_db TO postgres;