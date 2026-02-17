--liquibase formatted sql

--modulo de usuarios y seguridad (RBAC)

--changeset rafae:1
--comment: Creación de tabla de roles
CREATE TABLE roles (
    id UUID PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    is_active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertar roles básicos por defecto
INSERT INTO roles (id, name, description) VALUES
    (gen_random_uuid(), 'ADMIN', 'Administrador total del sistema'),
    (gen_random_uuid(), 'CUSTOMER', 'Cliente final que realiza compras'),
    (gen_random_uuid(), 'OPERATOR', 'Personal de taquilla o eventos');

--rollback DROP TABLE roles;

--changeset rafae:2
--comment: Creación de tabla de usuarios
CREATE TABLE users (
    id UUID PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    email VARCHAR(150) NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    role_id UUID NOT NULL,
    is_active BOOLEAN DEFAULT TRUE,
    last_login TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role_id);

--rollback DROP INDEX idx_users_role;
--rollback DROP INDEX idx_users_email;
--rollback DROP TABLE users;

--changeset rafae:3
--comment: Tabla intermedia para permisos específicos si se requiere granularidad (Opcional)
CREATE TABLE permissions (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(50) NOT NULL UNIQUE -- Ej: 'EVENT_CREATE', 'TICKET_REFUND'
);

CREATE TABLE role_permissions (
    role_id UUID NOT NULL,
    permission_id UUID NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_rp_role FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE,
    CONSTRAINT fk_rp_permission FOREIGN KEY (permission_id) REFERENCES permissions(id) ON DELETE CASCADE
);

--rollback DROP TABLE role_permissions;
--rollback DROP TABLE permissions;
