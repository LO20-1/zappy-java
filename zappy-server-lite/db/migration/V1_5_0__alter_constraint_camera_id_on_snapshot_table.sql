alter table snapshot
    drop foreign key snapshot_ibfk_1;

alter table snapshot
    add constraint snapshot_ibfk_1
        foreign key (camera_id) references camera (id)
            on delete cascade;