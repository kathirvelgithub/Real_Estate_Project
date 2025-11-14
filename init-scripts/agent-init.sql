-- Agent Service Database Initialization
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Create agents table
CREATE TABLE IF NOT EXISTS agents (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    password VARCHAR(255),
    license_number VARCHAR(50) UNIQUE NOT NULL,
    agency VARCHAR(100),
    specialization VARCHAR(100),
    biography TEXT,
    years_of_experience INTEGER DEFAULT 0,
    rating DECIMAL(3,2) DEFAULT 0.00,
    total_reviews INTEGER DEFAULT 0,
    properties_sold INTEGER DEFAULT 0,
    active_listings INTEGER DEFAULT 0,
    website VARCHAR(255),
    linkedin VARCHAR(255),
    facebook VARCHAR(255),
    instagram VARCHAR(255),
    service_areas TEXT,
    languages VARCHAR(255),
    commission_rate DECIMAL(5,2),
    status VARCHAR(20) DEFAULT 'ACTIVE',
    available_for_new_clients BOOLEAN DEFAULT true,
    profile_image_url VARCHAR(500),
    cover_image_url VARCHAR(500),
    achievements TEXT,
    certifications TEXT,
    office_address TEXT,
    city VARCHAR(100),
    state VARCHAR(100),
    zip_code VARCHAR(10),
    country VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create agent_reviews table
CREATE TABLE IF NOT EXISTS agent_reviews (
    id BIGSERIAL PRIMARY KEY,
    agent_id BIGINT NOT NULL,
    customer_id BIGINT,
    rating INTEGER CHECK (rating >= 1 AND rating <= 5),
    review_text TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (agent_id) REFERENCES agents(id) ON DELETE CASCADE
);

-- Insert sample agents
INSERT INTO agents (first_name, last_name, email, phone, license_number, agency, specialization, years_of_experience) VALUES 
('Michael', 'Johnson', 'michael.johnson@realestate.com', '+1234567893', 'LIC123456', 'Premium Realty', 'Residential Sales', 5),
('Sarah', 'Williams', 'sarah.williams@realestate.com', '+1234567894', 'LIC123457', 'Elite Properties', 'Commercial Real Estate', 8),
('David', 'Brown', 'david.brown@realestate.com', '+1234567895', 'LIC123458', 'HomeFinders Inc', 'Luxury Homes', 12)
ON CONFLICT (email) DO NOTHING;

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_agents_email ON agents(email);
CREATE INDEX IF NOT EXISTS idx_agents_license ON agents(license_number);
CREATE INDEX IF NOT EXISTS idx_agents_status ON agents(status);
CREATE INDEX IF NOT EXISTS idx_agents_specialization ON agents(specialization);
CREATE INDEX IF NOT EXISTS idx_agent_reviews_agent_id ON agent_reviews(agent_id);