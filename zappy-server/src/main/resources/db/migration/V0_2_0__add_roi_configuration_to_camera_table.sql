-- V0_2_0__add_roi_configuration_to_camera_table.sql

alter table camera
    add oc_param json not null after enabled;

alter table camera
    add lpr_param json not null after oc_param;

alter table camera
    add fr_param json not null after lpr_param;