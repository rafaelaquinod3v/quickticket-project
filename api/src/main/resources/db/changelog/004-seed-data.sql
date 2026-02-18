--liquibase formatted sql

--changeset rafae:seed-01
--comment: Datos maestros de Roles y Usuario de prueba (password: admin123)
INSERT INTO roles (id, name, description) VALUES
('a1a1a1a1-1111-1111-1111-aaaaaaaaaaaa', 'ADMIN', 'Administrador del sistema'),
('b2b2b2b2-2222-2222-2222-bbbbbbbbbbbb', 'CUSTOMER', 'Cliente final');

INSERT INTO users (id, username, email, password_hash, role_id) VALUES
('u1u1u1u1-1111-1111-1111-uuuuuuuuuuuu', 'admin', 'admin@quickticket.com', '$2a$10$8.UnVuG9HHgffUDAlk8q6uy5iyLzV.H8Yw.7f64S2f6fS2f6fS2f6', 'a1a1a1a1-1111-1111-1111-aaaaaaaaaaaa');

--rollback DELETE FROM users WHERE id = 'u1u1u1u1-1111-1111-1111-uuuuuuuuuuuu';
--rollback DELETE FROM roles WHERE id IN ('a1a1a1a1-1111-1111-1111-aaaaaaaaaaaa', 'b2b2b2b2-2222-2222-2222-bbbbbbbbbbbb');

--changeset rafae:seed-02
--comment: Datos del Recinto (Venue) y Asientos de prueba
INSERT INTO venues (id, name, address, total_capacity) VALUES
('v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', 'Teatro Nacional', 'Centro Histórico, San Salvador', 500);

-- Insertamos 4 asientos de prueba (Fila A)
INSERT INTO seats (id, venue_id, row_name, seat_number) VALUES
('s1s1s1s1-1111-1111-1111-ssssssssssss', 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', 'A', 1),
('s2s2s2s2-2222-2222-2222-ssssssssssss', 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', 'A', 2),
('s3s3s3s3-3333-3333-3333-ssssssssssss', 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', 'A', 3),
('s4s4s4s4-4444-4444-4444-ssssssssssss', 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', 'A', 4);

--rollback DELETE FROM seats WHERE venue_id = 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv';
--rollback DELETE FROM venues WHERE id = 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv';

--changeset rafae:seed-03
--comment: Evento, Horario y Precios
INSERT INTO events (id, name, description, category, active) VALUES
('e1e1e1e1-1111-1111-1111-eeeeeeeeeeee', 'Concierto Filarmónica', 'Un viaje por los clásicos', 'MUSICA', true);

INSERT INTO show_times (id, event_id, venue_id, start_time, available_tickets) VALUES
('st1st1st-1111-1111-1111-tttttttttttt', 'e1e1e1e1-1111-1111-1111-eeeeeeeeeeee', 'v1v1v1v1-1111-1111-1111-vvvvvvvvvvvv', '2026-05-20 20:00:00', 100);

INSERT INTO ticket_types (id, show_time_id, name, price, capacity) VALUES
('tt1tt1tt-1111-1111-1111-pppppppppppp', 'st1st1st-1111-1111-1111-tttttttttttt', 'VIP Numerado', 50.00, 50),
('tt2tt2tt-2222-2222-2222-pppppppppppp', 'st1st1st-1111-1111-1111-tttttttttttt', 'General', 25.00, 50);

--rollback DELETE FROM ticket_types WHERE show_time_id = 'st1st1st-1111-1111-1111-tttttttttttt';
--rollback DELETE FROM show_times WHERE id = 'st1st1st-1111-1111-1111-tttttttttttt';
--rollback DELETE FROM events WHERE id = 'e1e1e1e1-1111-1111-1111-eeeeeeeeeeee';
