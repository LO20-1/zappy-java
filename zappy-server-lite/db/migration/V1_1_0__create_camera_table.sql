-- V1_0_0__create_refresh_token_table.sql

CREATE TABLE camera
(
    id                         INT AUTO_INCREMENT PRIMARY KEY,
    name                       VARCHAR(50)                         NOT NULL,
    max_fps                    INT                                 NOT NULL,
    object_detection_threshold FLOAT                               NOT NULL,
    license_plate_threshold    FLOAT                               NOT NULL,
    ocr_threshold              FLOAT                               NOT NULL,
    source                     VARCHAR(100)                        NOT NULL,
    output                     VARCHAR(100)                        NOT NULL,
    topic                      VARCHAR(100)                        NOT NULL,
    created_by                 VARCHAR(50)                         NULL,
    modified_by                VARCHAR(50)                         NULL,
    created_on                 TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on                TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted                    BIT       DEFAULT b'0'              NULL
);
