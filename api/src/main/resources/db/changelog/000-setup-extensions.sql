--liquibase formatted sql

--changeset rafae:0
--comment: Habilitar extensión para UUIDs si no existe
CREATE EXTENSION IF NOT EXISTS pgcrypto;
--rollback DROP EXTENSION pgcrypto;