create table report
(
    id          int primary key auto_increment,
    snapshot_id int                                 not null,
    description text                                not null,
    officer     varchar(100)                        not null,
    created_by  varchar(50)                         null,
    modified_by varchar(50)                         null,
    created_on  timestamp default CURRENT_TIMESTAMP null,
    modified_on timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    deleted     bit       default b'0'              null,
    foreign key (snapshot_id) references snapshot (id)
);

create table report_tag
(
    id        int primary key auto_increment,
    report_id int,
    tag_id    int,
    foreign key (report_id) references report (id),
    foreign key (tag_id) references tag (id)
);