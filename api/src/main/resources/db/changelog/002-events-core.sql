--liquibase formatted sql

--modulo de eventos
--changeset rafae:1
CREATE TABLE events (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    category VARCHAR(100),
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE venues (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address TEXT NOT NULL,
    total_capacity INTEGER NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

--changeset rafae:2
CREATE TABLE show_times (
    id UUID PRIMARY KEY,
    event_id UUID NOT NULL,
    start_time TIMESTAMP NOT NULL,
    available_tickets INTEGER NOT NULL,
    CONSTRAINT fk_event FOREIGN KEY (event_id) REFERENCES events(id)
);

--rollback DROP TABLE show_times;
--rollback DROP TABLE venues;
--rollback DROP TABLE events;

--modulo de inventario y precios
--changeset rafae:3
CREATE TABLE ticket_types (
    id UUID PRIMARY KEY,
    show_time_id UUID NOT NULL,
    name VARCHAR(100) NOT NULL,
    price NUMERIC(12, 2) NOT NULL,
    capacity INTEGER,
    CONSTRAINT fk_show_time FOREIGN KEY (show_time_id) REFERENCES show_times(id)
);
CREATE INDEX idx_ticket_types_show_time ON ticket_types(show_time_id);

CREATE TABLE seats (
    id UUID PRIMARY KEY,
    venue_id UUID NOT NULL,
    row_name VARCHAR(10) NOT NULL, -- Ej: 'A', 'B', 'VIP-1'
    seat_number INTEGER NOT NULL,  -- Ej: 1, 2, 3
    is_blocked BOOLEAN DEFAULT FALSE,
    CONSTRAINT fk_venue FOREIGN KEY (venue_id) REFERENCES venues(id)
);

-- Crear un índice compuesto para agilizar la búsqueda de asientos por recinto
CREATE INDEX idx_seats_venue_row ON seats(venue_id, row_name);

--rollback DROP INDEX idx_ticket_types_show_time;
--rollback DROP TABLE ticket_types;
--rollback DROP INDEX idx_seats_venue_row;
--rollback DROP TABLE seats;

--modulo de reservas

--changeset rafae:4
--comment: Creación de tabla de reservaciones (bloqueos temporales de asientos)
CREATE TABLE reservations (
    id UUID PRIMARY KEY,
    show_time_id UUID NOT NULL,
    seat_id UUID,
    ticket_type_id UUID NOT NULL,
    user_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL, -- 'LOCKED', 'RELEASED', 'CONFIRMED'
    expires_at TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_res_showtime FOREIGN KEY (show_time_id) REFERENCES show_times(id),
    CONSTRAINT fk_res_tickettype FOREIGN KEY (ticket_type_id) REFERENCES ticket_types(id),
    CONSTRAINT fk_res_user FOREIGN KEY (user_id) REFERENCES users(id)
);
--rollback DROP TABLE reservations;

--changeset rafae:5
--comment: Creación de tabla de bookings (cabecera de la intención de compra)
CREATE TABLE bookings (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    total_amount DECIMAL(12, 2) NOT NULL,
    currency VARCHAR(3) DEFAULT 'USD',
    status VARCHAR(20) NOT NULL, -- 'PENDING_PAYMENT', 'PAID', 'CANCELLED', 'EXPIRED'
    expiration_timer TIMESTAMP NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
--rollback DROP TABLE bookings;

--changeset rafae:6
--comment: Creación de detalle de booking (relación entre la compra y las reservas)
CREATE TABLE booking_items (
    id UUID PRIMARY KEY,
    booking_id UUID NOT NULL,
    reservation_id UUID NOT NULL,
    unit_price DECIMAL(12, 2) NOT NULL,
    subtotal DECIMAL(12, 2) NOT NULL,
    CONSTRAINT fk_item_booking FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_reservation FOREIGN KEY (reservation_id) REFERENCES reservations(id)
);
--rollback DROP TABLE booking_items;

--changeset rafae:7
--comment: Índices para optimizar el lado de lectura (CQRS)
CREATE INDEX idx_reservations_expiry ON reservations(expires_at) WHERE status = 'LOCKED';
CREATE INDEX idx_bookings_user ON bookings(user_id);
--rollback DROP INDEX idx_reservations_expiry;
--rollback DROP INDEX idx_bookings_user;

--modulo de ventas (Confirmación Post-Pago)
--changeset rafae:8
--comment: Se genera cuando el booking pasa a estado 'PAID'
CREATE TABLE orders (
    id UUID PRIMARY KEY,
    booking_id UUID NOT NULL UNIQUE, -- Relación 1:1 con el proceso de pago
    user_id UUID NOT NULL,
    order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total_amount DECIMAL(12, 2) NOT NULL,
    tax_amount DECIMAL(12, 2) DEFAULT 0,
    status VARCHAR(20) DEFAULT 'completed',
    CONSTRAINT fk_order_booking FOREIGN KEY (booking_id) REFERENCES bookings(id),
    CONSTRAINT fk_order_user FOREIGN KEY (user_id) REFERENCES users(id)
);
--rollback DROP TABLE orders;

--changeset rafae:9
--comment: Emisión del documento físico/digital para el acceso
CREATE TABLE tickets (
    id UUID PRIMARY KEY,
    order_id UUID NOT NULL, -- Corregido a UUID para ser consistente
    reservation_id UUID NOT NULL, -- Para saber qué asiento/lugar ampara este ticket
    ticket_number VARCHAR(50) NOT NULL UNIQUE, -- Ej: T-1000567
    qr_code TEXT, -- Hash para validación en puerta
    issued_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_validated BOOLEAN DEFAULT FALSE, -- Para control de acceso (check-in)
    CONSTRAINT fk_ticket_order FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_ticket_reservation FOREIGN KEY (reservation_id) REFERENCES reservations(id)
);
--rollback DROP TABLE tickets;
