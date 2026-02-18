--liquibase formatted sql

--changeset rafae:15
--comment: Agregar venue_id a show_times para permitir multirecinto y flexibilidad geográfica
ALTER TABLE show_times ADD COLUMN venue_id UUID;
-- Nota: Primero la agregamos como opcional para evitar errores si ya hay datos,
-- luego se llena y se pone NOT NULL si es necesario.
ALTER TABLE show_times ADD CONSTRAINT fk_showtime_venue FOREIGN KEY (venue_id) REFERENCES venues(id);

--rollback ALTER TABLE show_times DROP CONSTRAINT fk_showtime_venue;
--rollback ALTER TABLE show_times DROP COLUMN venue_id;
