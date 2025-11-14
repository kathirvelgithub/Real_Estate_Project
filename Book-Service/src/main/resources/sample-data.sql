-- Sample data for Book Service testing

-- Insert sample bookings
INSERT INTO bookings 
(property_id, customer_id, agent_id, booking_date_time, status, booking_type, notes, duration_minutes) 
VALUES 
(1, 1, 1, '2025-01-15 10:00:00', 'PENDING', 'VIEWING', 'Initial property viewing for potential buyer', 90),
(2, 2, 1, '2025-01-16 14:00:00', 'CONFIRMED', 'INSPECTION', 'Pre-purchase inspection appointment', 120),
(3, 1, 2, '2025-01-17 11:00:00', 'PENDING', 'CONSULTATION', 'Investment property consultation', 60),
(1, 3, 1, '2025-01-18 15:30:00', 'CONFIRMED', 'SITE_VISIT', 'Site visit with family members', 75),
(4, 2, 2, '2025-01-19 09:00:00', 'COMPLETED', 'VIEWING', 'Property showing completed successfully', 60),
(5, 4, 1, '2025-01-20 16:00:00', 'CANCELLED', 'MEETING', 'Client cancelled due to scheduling conflict', 45),
(2, 3, 2, '2025-01-21 13:00:00', 'PENDING', 'INSPECTION', 'Detailed property inspection', 90),
(6, 1, 1, '2025-01-22 10:30:00', 'CONFIRMED', 'VIEWING', 'Second viewing requested by client', 60);

-- Update cancelled booking with reason
UPDATE bookings 
SET cancelled_reason = 'Client had emergency and could not attend', 
    cancelled_at = '2025-01-19 14:30:00' 
WHERE status = 'CANCELLED';