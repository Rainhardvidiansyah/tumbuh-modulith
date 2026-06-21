DROP TABLE IF EXISTS user_authorities;
DROP TABLE IF EXISTS authorities;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    username VARCHAR(255),
    enabled BOOLEAN NOT NULL DEFAULT FALSE,
    created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT NULL,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP DEFAULT NULL
);

CREATE TABLE authorities (
    id BIGSERIAL PRIMARY KEY,
    authorities_name VARCHAR(255) NOT NULL,
    created_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_date TIMESTAMP DEFAULT NULL,
    updated_by VARCHAR(255),
    deleted_at TIMESTAMP DEFAULT NULL
);

CREATE TABLE user_authorities (
    user_id BIGINT NOT NULL,
    authorities_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, authorities_id),
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (authorities_id) REFERENCES authorities(id)
);

INSERT INTO users (email, password, username, enabled) VALUES
('rainhard@email.com', '$2a$12$6u8Mp34rZLl7oONcEgeAHOBX1kdU7dCyXb7vPgR.6IvuWYV1u0iu.', 'rainhard', true),
('maulida@email.com', '$2a$12$6u8Mp34rZLl7oONcEgeAHOBX1kdU7dCyXb7vPgR.6IvuWYV1u0iu.', 'maulida', true),
('bintang@example.com', '$2a$12$6u8Mp34rZLl7oONcEgeAHOBX1kdU7dCyXb7vPgR.6IvuWYV1u0iu.', 'bintang', false),
('ratna@example.com', '$2a$12$6u8Mp34rZLl7oONcEgeAHOBX1kdU7dCyXb7vPgR.6IvuWYV1u0iu.', 'ratna', false),
('mahoka@example.com', '$2a$12$6u8Mp34rZLl7oONcEgeAHOBX1kdU7dCyXb7vPgR.6IvuWYV1u0iu.', 'ratna', true);


INSERT INTO authorities (authorities_name) VALUES
('ROLE_SUPER_ADMIN'),
('ROLE_ADMIN'),
('ROLE_MODERATOR'),
('ROLE_USER');

INSERT INTO user_authorities (user_id, authorities_id)
VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 4);