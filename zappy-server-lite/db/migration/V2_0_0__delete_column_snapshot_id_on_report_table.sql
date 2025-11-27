alter table report
    drop foreign key report_ibfk_1;

alter table report
    drop column snapshot_id;

alter table report
    add license_plate_value varchar(50) not null after id;

alter table report
    add full_frame_image_url varchar(255) not null after license_plate_value;

alter table report
    add vehicle_image_url varchar(255) null after full_frame_image_url;

alter table report
    add license_plate_image_url varchar(255) not null after vehicle_image_url;

