--liquibase formatted sql

--changeset rafae:seed-01
--comment: Datos maestros de Roles y Usuario de prueba (password: admin123)
INSERT INTO roles (id, name, description) VALUES
('780d7f8d-89ba-4f11-8a97-26e77decbe28', 'SYSADMIN', 'Administrador del sistema'),
('8c3c954f-5c84-41a4-b06b-f015028de48e', 'SYSCUSTOMER', 'Cliente final');

INSERT INTO users (id, username, email, password_hash, role_id) VALUES
('334135e9-b11b-4185-abeb-87fe31c50f5e', 'admin', 'admin@quickticket.com', '$2a$10$8.UnVuG9HHgffUDAlk8q6uy5iyLzV.H8Yw.7f64S2f6fS2f6fS2f6', '780d7f8d-89ba-4f11-8a97-26e77decbe28');

--rollback DELETE FROM users WHERE id = '334135e9-b11b-4185-abeb-87fe31c50f5e';
--rollback DELETE FROM roles WHERE id IN ('780d7f8d-89ba-4f11-8a97-26e77decbe28', '8c3c954f-5c84-41a4-b06b-f015028de48e');

--changeset rafae:seed-02
--comment: Datos del Recinto (Venue) y Asientos de prueba
INSERT INTO venues (id, name, address, total_capacity) VALUES
('e924ad14-d8e3-4f3d-b116-dd894720c785', 'Teatro Nacional', 'Centro Histórico, San Salvador', 500);

-- Insertamos 4 asientos de prueba (Fila A)
INSERT INTO seats (id, venue_id, row_name, seat_number) VALUES
('2f7fecc9-75ea-4453-86f1-e9862bfcc2d6', 'e924ad14-d8e3-4f3d-b116-dd894720c785', 'A', 1),
('0e1463f1-7883-4a66-a273-6717beb23649', 'e924ad14-d8e3-4f3d-b116-dd894720c785', 'A', 2),
('e3e4c923-3d10-4c29-aa7d-90241df89bda', 'e924ad14-d8e3-4f3d-b116-dd894720c785', 'A', 3),
('9c026761-7319-4576-a2b7-8a28caa43daa', 'e924ad14-d8e3-4f3d-b116-dd894720c785', 'A', 4);

--rollback DELETE FROM seats WHERE venue_id = 'e924ad14-d8e3-4f3d-b116-dd894720c785';
--rollback DELETE FROM venues WHERE id = 'e924ad14-d8e3-4f3d-b116-dd894720c785';

--changeset rafae:seed-03
--comment: Evento, Horario y Precios
INSERT INTO events (id, name, description, category, active) VALUES
('af3af570-c810-488d-a351-ee0b220b4167', 'Concierto Filarmónica', 'Un viaje por los clásicos', 'MUSICA', true);

INSERT INTO show_times (id, event_id, venue_id, start_time, available_tickets) VALUES
('c9b7fad8-4e04-4318-b3c8-520ac1d175f5', 'af3af570-c810-488d-a351-ee0b220b4167', 'e924ad14-d8e3-4f3d-b116-dd894720c785', '2026-05-20 20:00:00', 100);

INSERT INTO ticket_types (id, show_time_id, name, price, capacity) VALUES
('482eeb3d-bde4-4c5c-850d-463769205592', 'c9b7fad8-4e04-4318-b3c8-520ac1d175f5', 'VIP Numerado', 50.00, 50),
('cc2185b9-af9f-426c-aec8-08e5d8c5159f', 'c9b7fad8-4e04-4318-b3c8-520ac1d175f5', 'General', 25.00, 50);

--rollback DELETE FROM ticket_types WHERE show_time_id = 'c9b7fad8-4e04-4318-b3c8-520ac1d175f5';
--rollback DELETE FROM show_times WHERE id = 'c9b7fad8-4e04-4318-b3c8-520ac1d175f5';
--rollback DELETE FROM events WHERE id = 'af3af570-c810-488d-a351-ee0b220b4167';

--changeset rafae:seed-04
--comment: Datos maestros de customer (password: admin123)

INSERT INTO users (id, username, email, password_hash, role_id) VALUES
    ('bdfa737e-a849-4909-8ea2-d6a020a183ee', 'customer', 'customer@quickticket.com', '$2a$10$8.UnVuG9HHgffUDAlk8q6uy5iyLzV.H8Yw.7f64S2f6fS2f6fS2f6', '8c3c954f-5c84-41a4-b06b-f015028de48e');

--rollback DELETE FROM users WHERE id = 'bdfa737e-a849-4909-8ea2-d6a020a183ee';