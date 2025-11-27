alter table report
    add camera_name varchar(50) not null after id;

alter table report
    add captured_on timestamp not null default current_timestamp after modified_by;