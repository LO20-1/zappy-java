-- V0_1_0__create_refresh_token_table.sql

CREATE TABLE refresh_token
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    username         VARCHAR(50)                         NOT NULL,
    token            VARCHAR(100)                        NOT NULL,
    expired_on       TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    created_by       VARCHAR(50)                         NULL,
    modified_by      VARCHAR(50)                         NULL,
    created_on       TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on      TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted          BIT       DEFAULT b'0'              NULL
);
