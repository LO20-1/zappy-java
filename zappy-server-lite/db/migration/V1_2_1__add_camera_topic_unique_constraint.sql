-- V1_2_1__add_camera_topic_unique_constraint.sql

alter table camera
    add unique (topic);
