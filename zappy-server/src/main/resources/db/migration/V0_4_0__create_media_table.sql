-- V0_4_0__create_media_table.sql

CREATE TABLE media
(
    id        INT AUTO_INCREMENT NOT NULL,
    `path`    VARCHAR(100)       NOT NULL,
    mime_type VARCHAR(50)        NOT NULL,
    file_name VARCHAR(50)        NOT NULL,
    file_size INT                NOT NULL,
    created_by  VARCHAR(50)                         NULL,
    modified_by VARCHAR(50)                         NULL,
    created_on  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted     BIT       DEFAULT B'0'              NULL,
    CONSTRAINT pk_media PRIMARY KEY (id)
);