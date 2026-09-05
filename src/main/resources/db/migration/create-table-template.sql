-- ===========================
-- DROP TABLES
-- ===========================

DROP TABLE IF EXISTS oauth2_authorization_consent CASCADE;
DROP TABLE IF EXISTS oauth2_authorization CASCADE;
DROP TABLE IF EXISTS oauth2_registered_client CASCADE;

DROP TABLE IF EXISTS role_permissions CASCADE;
DROP TABLE IF EXISTS user_roles CASCADE;

DROP TABLE IF EXISTS permissions CASCADE;
DROP TABLE IF EXISTS roles CASCADE;
DROP TABLE IF EXISTS users CASCADE;


-- ===========================
-- USERS
-- ===========================

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- ===========================
-- ROLES
-- ===========================

CREATE TABLE roles (
    role_id SERIAL PRIMARY KEY,
    role_name VARCHAR(50) NOT NULL UNIQUE
);


-- ===========================
-- PERMISSIONS
-- ===========================

CREATE TABLE permissions (
    permission_id SERIAL PRIMARY KEY,
    permission_name VARCHAR(50) NOT NULL UNIQUE
);


-- ===========================
-- USER_ROLES
-- ===========================

CREATE TABLE user_roles (

    user_id INT NOT NULL,
    role_id INT NOT NULL,

    PRIMARY KEY (user_id, role_id),

    CONSTRAINT fk_user_roles_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_user_roles_role
        FOREIGN KEY (role_id)
        REFERENCES roles(role_id)
        ON DELETE CASCADE
);


-- ===========================
-- ROLE_PERMISSIONS
-- ===========================

CREATE TABLE role_permissions (

    role_id INT NOT NULL,
    permission_id INT NOT NULL,

    PRIMARY KEY (role_id, permission_id),

    CONSTRAINT fk_role_permissions_role
        FOREIGN KEY (role_id)
        REFERENCES roles(role_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_role_permissions_permission
        FOREIGN KEY (permission_id)
        REFERENCES permissions(permission_id)
        ON DELETE CASCADE
);


-- ===========================
-- OAUTH2 REGISTERED CLIENT
-- ===========================

CREATE TABLE oauth2_registered_client (

    id VARCHAR(100) PRIMARY KEY,

    client_id VARCHAR(100) NOT NULL UNIQUE,

    client_secret VARCHAR(255) NOT NULL,

    redirect_uri VARCHAR(255) NOT NULL,

    grant_types VARCHAR(255) NOT NULL,

    scopes VARCHAR(255) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- ===========================
-- OAUTH2 AUTHORIZATION
-- ===========================

CREATE TABLE oauth2_authorization (

    id VARCHAR(100) PRIMARY KEY,

    user_id INT NOT NULL,

    client_id VARCHAR(100) NOT NULL,

    access_token VARCHAR(500) UNIQUE NOT NULL,

    refresh_token VARCHAR(500) UNIQUE NOT NULL,

    expires_at TIMESTAMP NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_authorization_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_authorization_client
        FOREIGN KEY (client_id)
        REFERENCES oauth2_registered_client(id)
        ON DELETE CASCADE
);


-- ===========================
-- OAUTH2 AUTHORIZATION CONSENT
-- ===========================

CREATE TABLE oauth2_authorization_consent (

    id SERIAL PRIMARY KEY,

    user_id INT NOT NULL,

    client_id VARCHAR(100) NOT NULL,

    scopes VARCHAR(255) NOT NULL,

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_consent_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_consent_client
        FOREIGN KEY (client_id)
        REFERENCES oauth2_registered_client(id)
        ON DELETE CASCADE
);


-- ===========================
-- INITIAL ROLES
-- ===========================

INSERT INTO roles (role_name)
VALUES
('USER'),
('ADMIN');


-- ===========================
-- VERIFICATION
-- ===========================



CREATE TABLE IF NOT EXISTS oauth2_authorization (
    id                              VARCHAR(100) NOT NULL PRIMARY KEY,
    registered_client_id            VARCHAR(100) NOT NULL,
    principal_name                  VARCHAR(200) NOT NULL,
    authorization_grant_type        VARCHAR(100) NOT NULL,
    authorized_scopes               VARCHAR(1000),
    attributes                      TEXT,
    state                           VARCHAR(500),

    authorization_code_value        TEXT,
    authorization_code_issued_at    TIMESTAMP,
    authorization_code_expires_at   TIMESTAMP,
    authorization_code_metadata     TEXT,

    access_token_value              TEXT,
    access_token_issued_at          TIMESTAMP,
    access_token_expires_at         TIMESTAMP,
    access_token_metadata           TEXT,
    access_token_type               VARCHAR(100),
    access_token_scopes             VARCHAR(1000),

    refresh_token_value             TEXT,
    refresh_token_issued_at         TIMESTAMP,
    refresh_token_expires_at        TIMESTAMP,
    refresh_token_metadata          TEXT,

    oidc_id_token_value             TEXT,
    oidc_id_token_issued_at         TIMESTAMP,
    oidc_id_token_expires_at        TIMESTAMP,
    oidc_id_token_metadata          TEXT,
    oidc_id_token_claims            TEXT,

    user_code_value                 TEXT,
    user_code_issued_at             TIMESTAMP,
    user_code_expires_at            TIMESTAMP,
    user_code_metadata               TEXT,

    device_code_value               TEXT,
    device_code_issued_at           TIMESTAMP,
    device_code_expires_at          TIMESTAMP,
    device_code_metadata            TEXT
);


drop table if exists oauth2_authorization_consent;


CREATE TABLE oauth2_authorization_consent (
    registered_client_id varchar(100) NOT NULL,
    principal_name        varchar(200) NOT NULL,
    authorities           varchar(1000) NOT NULL,
    PRIMARY KEY (registered_client_id, principal_name)
);



select * from oauth2_authorization;
select * from oauth2_authorization_consent;

select * from roles;

select * from permissions;

select * from user_roles;

select * from role_permissions;

insert into permissions (permission_name) values ('READ_MOVIE');
insert into permissions (permission_name) values ('CREATE_MOVIE');
insert into permissions (permission_name) values ('UPDATE_MOVIE');
insert into permissions (permission_name) values ('DELETE_MOVIE');
insert into permissions (permission_name) values ('SEARCH_MOVIE');


INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r, permissions p
WHERE r.role_name = 'USER'
  AND p.permission_name IN ('READ_MOVIE', 'SEARCH_MOVIE');

INSERT INTO role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r, permissions p
WHERE r.role_name = 'ADMIN';



SELECT
    r.role_name AS role,
    p.permission_name AS permission
FROM role_permissions rp
JOIN roles r
    ON r.role_id = rp.role_id
JOIN permissions p
    ON p.permission_id = rp.permission_id
ORDER BY r.role_name, p.permission_name;




SELECT * from roles;
select * from permissions;
select * from role_permissions;

delete from users where users.username = 'admin';

insert into role_permissions(role_id, permission_id) VALUES(
    (SELECT role_id FROM roles WHERE role_name = 'ADMIN'),
    (SELECT permission_id FROM permissions WHERE permission_name = 'READ_MOVIE')
);

insert into permissions (permission_name) values ('READ_SHOWTIME');
insert into permissions (permission_name) values ('CREATE_SHOWTIME');
insert into permissions (permission_name) values ('UPDATE_SHOWTIME');
insert into permissions (permission_name) values ('DELETE_SHOWTIME');      

insert into role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r, permissions p
WHERE r.role_name = 'USER'
  AND p.permission_name IN ('READ_SHOWTIME');       

insert into role_permissions (role_id, permission_id)
SELECT r.role_id, p.permission_id
FROM roles r, permissions p
WHERE r.role_name = 'ADMIN' 
  AND p.permission_name IN ('READ_SHOWTIME', 'CREATE_SHOWTIME', 'UPDATE_SHOWTIME', 'DELETE_SHOWTIME');