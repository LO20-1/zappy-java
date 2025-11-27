-- V1_2_0__create_snapshot_table.sql

CREATE TABLE snapshot
(
    id                      INT PRIMARY KEY AUTO_INCREMENT,
    license_plate_value     VARCHAR(50)                         NOT NULL,
    captured_on             DATETIME                            NOT NULL,
    source                  VARCHAR(100)                        NOT NULL,
    full_frame_image_url    VARCHAR(100)                        NOT NULL,
    vehicle_image_url       VARCHAR(100)                        NOT NULL,
    license_plate_image_url VARCHAR(100)                        NOT NULL,
    inference               JSON                                NOT NULL,
    vehicle_info            JSON                                NULL,
    camera_id               INT                                 NOT NULL,
    created_by              VARCHAR(50)                         NULL,
    modified_by             VARCHAR(50)                         NULL,
    created_on              TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on             TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted                 BIT       DEFAULT b'0'              NULL,
    FOREIGN KEY (camera_id) REFERENCES camera (id)
);