-- V0_5_0__create_target_face_table.sql

create table fr_target_face
(
    id          int auto_increment primary key,
    name        varchar(50)                         not null,
    birthdate   timestamp                           not null,
    gender      varchar(50)                         not null,
    description varchar(50)                         not null,
    fr_list_id  int                                 null,
    created_by  varchar(50)                         null,
    modified_by varchar(50)                         null,
    created_on  timestamp default CURRENT_TIMESTAMP null,
    modified_on timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    deleted     bit       default b'0'              null,
    constraint fr_target_face_fr_list_id_fk
        foreign key (fr_list_id) references fr_list (id)
            on delete set null
);

create table fr_target_face_media
(
    id             int auto_increment,
    target_face_id int null,
    media_id       int null,
    constraint fr_target_face_media_pk
        primary key (id),
    constraint fr_target_face_media_fr_target_face_id_fk
        foreign key (target_face_id) references fr_target_face (id),
    constraint fr_target_face_media_media_id_fk
        foreign key (media_id) references media (id)
);

