-- Property Service Database Initialization
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Create properties table
CREATE TABLE IF NOT EXISTS properties (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    address TEXT NOT NULL,
    city VARCHAR(100),
    state VARCHAR(100),
    zip_code VARCHAR(10),
    country VARCHAR(100) DEFAULT 'USA',
    latitude DECIMAL(10,8),
    longitude DECIMAL(11,8),
    price DECIMAL(15,2) NOT NULL,
    property_type VARCHAR(50) NOT NULL,
    status VARCHAR(20) DEFAULT 'AVAILABLE',
    bedrooms INTEGER,
    bathrooms INTEGER,
    square_feet INTEGER,
    lot_size DECIMAL(10,2),
    year_built INTEGER,
    garage_spaces INTEGER DEFAULT 0,
    agent_id BIGINT,
    owner_id BIGINT,
    listing_date DATE DEFAULT CURRENT_DATE,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    virtual_tour_url VARCHAR(500),
    video_url VARCHAR(500),
    mls_number VARCHAR(50),
    hoa_fee DECIMAL(10,2),
    property_tax DECIMAL(10,2),
    heating_type VARCHAR(50),
    cooling_type VARCHAR(50),
    parking VARCHAR(100),
    flooring VARCHAR(100),
    appliances TEXT,
    features TEXT,
    neighborhood_info TEXT,
    school_district VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create property_images table
CREATE TABLE IF NOT EXISTS property_images (
    id BIGSERIAL PRIMARY KEY,
    property_id BIGINT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    caption VARCHAR(255),
    is_primary BOOLEAN DEFAULT false,
    display_order INTEGER DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (property_id) REFERENCES properties(id) ON DELETE CASCADE
);

-- Insert sample properties
INSERT INTO properties (title, description, address, city, state, zip_code, price, property_type, bedrooms, bathrooms, square_feet, agent_id) VALUES 
('Beautiful Family Home', 'Spacious 4-bedroom house in quiet neighborhood', '123 Maple Street', 'Springfield', 'IL', '62701', 350000.00, 'SINGLE_FAMILY', 4, 3, 2500, 1),
('Modern Downtown Condo', 'Luxury condo with city views', '456 Urban Plaza', 'Springfield', 'IL', '62702', 275000.00, 'CONDO', 2, 2, 1200, 2),
('Commercial Office Space', 'Prime location for business', '789 Business Ave', 'Springfield', 'IL', '62703', 500000.00, 'COMMERCIAL', null, null, 3000, 2)
ON CONFLICT DO NOTHING;

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_properties_status ON properties(status);
CREATE INDEX IF NOT EXISTS idx_properties_type ON properties(property_type);
CREATE INDEX IF NOT EXISTS idx_properties_price ON properties(price);
CREATE INDEX IF NOT EXISTS idx_properties_city ON properties(city);
CREATE INDEX IF NOT EXISTS idx_properties_agent_id ON properties(agent_id);
CREATE INDEX IF NOT EXISTS idx_property_images_property_id ON property_images(property_id);