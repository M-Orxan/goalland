ALTER TABLE reservations
    ADD COLUMN reservation_time TIME;

UPDATE reservations
SET reservation_time = start_time;

ALTER TABLE reservations
    ALTER COLUMN reservation_time SET NOT NULL;

ALTER TABLE reservations
    DROP CONSTRAINT chk_reservations_duration;

ALTER TABLE reservations
    DROP COLUMN start_time,
    DROP COLUMN end_time;

ALTER TABLE reservations
    DROP CONSTRAINT chk_reservations_customer_phone;

ALTER TABLE reservations
    ADD CONSTRAINT chk_reservations_customer_phone
        CHECK (customer_phone ~ '^[0-9+]+$');
