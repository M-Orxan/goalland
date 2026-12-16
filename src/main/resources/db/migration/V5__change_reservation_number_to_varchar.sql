ALTER TABLE reservations
ALTER COLUMN reservation_number TYPE VARCHAR(16),
    ADD CONSTRAINT chk_reservations_reservation_number_format
        CHECK (reservation_number ~ '^GL-[0-9]{6}-[A-Z0-9]{6}$');