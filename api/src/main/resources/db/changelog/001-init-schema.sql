--liquibase formatted sql

--modulo de usuarios y seguridad
--users
--roles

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
--venues
--changeset rafae:2
CREATE TABLE show_times (
    id UUID PRIMARY KEY,
    event_id UUID NOT NULL,
    start_time TIMESTAMP NOT NULL,
    available_tickets INTEGER NOT NULL,
    CONSTRAINT fk_event FOREIGN KEY (event_id) REFERENCES events(id)
);

--rollback DROP TABLE show_times;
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
--seats
--rollback DROP INDEX idx_ticket_types_show_time;
--rollback DROP TABLE ticket_types;

--modulo de ventas y reservas
--reservations
--orders
--tickets