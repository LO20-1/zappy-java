-- V0_3_0__create_fr_list_table.sql

CREATE TABLE fr_list
(
    id          INT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(50)                         NOT NULL,
    color       VARCHAR(7)                          NOT NULL,
    created_by  VARCHAR(50)                         NULL,
    modified_by VARCHAR(50)                         NULL,
    created_on  TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL,
    modified_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP NULL ON UPDATE CURRENT_TIMESTAMP,
    deleted     BIT       DEFAULT B'0'              NULL
);
