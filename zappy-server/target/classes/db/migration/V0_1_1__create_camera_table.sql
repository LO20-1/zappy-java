-- V0_1_0__create_camera_table.sql

CREATE TABLE camera
(
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    name                VARCHAR(50)                         NOT NULL,
    camera_tags         VARCHAR(100)                        NOT NULL,
    rtsp_url            VARCHAR(100)                        NOT NULL,
    ai_engines          VARCHAR(100)                        NOT NULL,
    enabled             BOOLEAN                             NOT NULL,
    created_by          VARCHAR(50)                         NULL,
    modified_by         VARCHAR(50)                         NULL,
    created_on          TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on         TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted             BIT       DEFAULT b'0'              NULL
);