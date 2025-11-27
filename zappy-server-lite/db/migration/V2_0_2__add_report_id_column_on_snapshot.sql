alter table snapshot
    add report_id int null after camera_id;

alter table snapshot
    add constraint snapshot_report_id_fk
        foreign key (report_id) references report (id)
            on delete set null;