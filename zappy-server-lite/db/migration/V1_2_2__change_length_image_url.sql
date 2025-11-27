-- V1_2_2__change_length_image_url.sql

alter table snapshot
    modify full_frame_image_url varchar(255) not null;

alter table snapshot
    modify vehicle_image_url varchar(255) not null;

alter table snapshot
    modify license_plate_image_url varchar(255) not null;

