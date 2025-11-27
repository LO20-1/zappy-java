alter table snapshot
    add license_plate_conf double not null after license_plate_value;

alter table snapshot
    drop column vehicle_info;

alter table snapshot
    add confirmation_status varchar(50) default 'PENDING' not null after inference;

