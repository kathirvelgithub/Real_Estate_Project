-- Book Service Database Setup
-- Database creation for PostgreSQL

-- Create database (run this manually in PostgreSQL)
-- CREATE DATABASE bookdb;

-- Connect to bookdb and run the following:

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGSERIAL PRIMARY KEY,
    property_id BIGINT NOT NULL,
    customer_id BIGINT NOT NULL,
    agent_id BIGINT,
    booking_date_time TIMESTAMP NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    booking_type VARCHAR(20) NOT NULL,
    notes VARCHAR(1000),
    duration_minutes INTEGER DEFAULT 60,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cancelled_reason VARCHAR(500),
    cancelled_at TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_bookings_property_id ON bookings(property_id);
CREATE INDEX IF NOT EXISTS idx_bookings_customer_id ON bookings(customer_id);
CREATE INDEX IF NOT EXISTS idx_bookings_agent_id ON bookings(agent_id);
CREATE INDEX IF NOT EXISTS idx_bookings_status ON bookings(status);
CREATE INDEX IF NOT EXISTS idx_bookings_booking_date_time ON bookings(booking_date_time);
CREATE INDEX IF NOT EXISTS idx_bookings_booking_type ON bookings(booking_type);
CREATE INDEX IF NOT EXISTS idx_bookings_created_at ON bookings(created_at);

-- Add check constraints
ALTER TABLE bookings ADD CONSTRAINT chk_booking_status 
    CHECK (status IN ('PENDING', 'CONFIRMED', 'COMPLETED', 'CANCELLED', 'NO_SHOW'));

ALTER TABLE bookings ADD CONSTRAINT chk_booking_type 
    CHECK (booking_type IN ('VIEWING', 'INSPECTION', 'CONSULTATION', 'MEETING', 'SITE_VISIT'));

ALTER TABLE bookings ADD CONSTRAINT chk_duration_positive 
    CHECK (duration_minutes > 0);

-- Create function to update updated_at timestamp
CREATE OR REPLACE FUNCTION update_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = CURRENT_TIMESTAMP;
    RETURN NEW;
END;
$$ language 'plpgsql';

-- Create trigger to automatically update updated_at
DROP TRIGGER IF EXISTS update_bookings_updated_at ON bookings;
CREATE TRIGGER update_bookings_updated_at
    BEFORE UPDATE ON bookings
    FOR EACH ROW
    EXECUTE FUNCTION update_updated_at_column();