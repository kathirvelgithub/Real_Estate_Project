-- Book Service Database Initialization
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Create bookings table
CREATE TABLE IF NOT EXISTS bookings (
    id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL,
    property_id BIGINT NOT NULL,
    agent_id BIGINT,
    booking_date TIMESTAMP NOT NULL,
    booking_type VARCHAR(50) DEFAULT 'VIEWING',
    status VARCHAR(20) DEFAULT 'PENDING',
    duration_minutes INTEGER DEFAULT 60,
    notes TEXT,
    special_requirements TEXT,
    confirmation_code VARCHAR(20) UNIQUE,
    booking_source VARCHAR(50) DEFAULT 'ONLINE',
    reminder_sent BOOLEAN DEFAULT false,
    feedback_rating INTEGER CHECK (feedback_rating >= 1 AND feedback_rating <= 5),
    feedback_comment TEXT,
    cancelled_reason TEXT,
    cancelled_at TIMESTAMP,
    cancelled_by BIGINT,
    rescheduled_from BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create booking_attendees table
CREATE TABLE IF NOT EXISTS booking_attendees (
    id BIGSERIAL PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    attendee_name VARCHAR(100) NOT NULL,
    attendee_email VARCHAR(100),
    attendee_phone VARCHAR(20),
    relationship VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE
);

-- Create booking_history table for audit trail
CREATE TABLE IF NOT EXISTS booking_history (
    id BIGSERIAL PRIMARY KEY,
    booking_id BIGINT NOT NULL,
    old_status VARCHAR(20),
    new_status VARCHAR(20),
    old_booking_date TIMESTAMP,
    new_booking_date TIMESTAMP,
    changed_by BIGINT,
    change_reason TEXT,
    changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE
);

-- Function to generate confirmation code
CREATE OR REPLACE FUNCTION generate_confirmation_code()
RETURNS TEXT AS $$
BEGIN
    RETURN UPPER(SUBSTRING(MD5(RANDOM()::TEXT) FROM 1 FOR 8));
END;
$$ LANGUAGE plpgsql;

-- Trigger to auto-generate confirmation code
CREATE OR REPLACE FUNCTION set_confirmation_code()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.confirmation_code IS NULL THEN
        NEW.confirmation_code := generate_confirmation_code();
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trigger_set_confirmation_code
    BEFORE INSERT ON bookings
    FOR EACH ROW EXECUTE FUNCTION set_confirmation_code();

-- Insert sample bookings
INSERT INTO bookings (customer_id, property_id, agent_id, booking_date, booking_type, status) VALUES 
(1, 1, 1, '2025-12-01 10:00:00', 'VIEWING', 'CONFIRMED'),
(2, 2, 2, '2025-12-02 14:00:00', 'VIEWING', 'PENDING'),
(1, 3, 2, '2025-12-03 11:00:00', 'CONSULTATION', 'CONFIRMED')
ON CONFLICT DO NOTHING;

-- Create indexes
CREATE INDEX IF NOT EXISTS idx_bookings_customer_id ON bookings(customer_id);
CREATE INDEX IF NOT EXISTS idx_bookings_property_id ON bookings(property_id);
CREATE INDEX IF NOT EXISTS idx_bookings_agent_id ON bookings(agent_id);
CREATE INDEX IF NOT EXISTS idx_bookings_status ON bookings(status);
CREATE INDEX IF NOT EXISTS idx_bookings_date ON bookings(booking_date);
CREATE INDEX IF NOT EXISTS idx_bookings_confirmation_code ON bookings(confirmation_code);
CREATE INDEX IF NOT EXISTS idx_booking_attendees_booking_id ON booking_attendees(booking_id);
CREATE INDEX IF NOT EXISTS idx_booking_history_booking_id ON booking_history(booking_id);