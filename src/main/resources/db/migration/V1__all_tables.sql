CREATE TABLE users
(
    id       BIGINT AUTO_INCREMENT primary key,
    name     VARCHAR(255) NOT NULL,
    email    VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);
