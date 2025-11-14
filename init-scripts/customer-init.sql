-- Customer Service Database Initialization
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Create customers table
CREATE TABLE IF NOT EXISTS customers (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    address TEXT,
    date_of_birth DATE,
    customer_type VARCHAR(20) DEFAULT 'INDIVIDUAL',
    status VARCHAR(20) DEFAULT 'ACTIVE',
    password VARCHAR(255),
    failed_login_attempts INTEGER DEFAULT 0,
    account_locked BOOLEAN DEFAULT false,
    last_login_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create customer_preferences table
CREATE TABLE IF NOT EXISTS customer_preferences (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    property_type VARCHAR(50),
    min_price DECIMAL(15,2),
    max_price DECIMAL(15,2),
    preferred_location VARCHAR(100),
    bedrooms INTEGER,
    bathrooms INTEGER,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO customers (name, email, phone, address, customer_type) VALUES 
('John Doe', 'john.doe@email.com', '+1234567890', '123 Main St, City, State', 'INDIVIDUAL'),
('Jane Smith', 'jane.smith@email.com', '+1234567891', '456 Oak Ave, City, State', 'INDIVIDUAL'),
('ABC Corp', 'contact@abccorp.com', '+1234567892', '789 Business Blvd, City, State', 'CORPORATE')
ON CONFLICT (email) DO NOTHING;

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_customers_email ON customers(email);
CREATE INDEX IF NOT EXISTS idx_customers_phone ON customers(phone);
CREATE INDEX IF NOT EXISTS idx_customers_status ON customers(status);
CREATE INDEX IF NOT EXISTS idx_customer_preferences_customer_id ON customer_preferences(customer_id);