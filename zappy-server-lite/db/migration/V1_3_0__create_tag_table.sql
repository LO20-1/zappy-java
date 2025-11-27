create table tag
(
    id          int primary key auto_increment,
    label       varchar(50),
    created_by  varchar(50)                         null,
    modified_by varchar(50)                         null,
    created_on  timestamp default CURRENT_TIMESTAMP null,
    modified_on timestamp default CURRENT_TIMESTAMP null on update CURRENT_TIMESTAMP,
    deleted     bit       default b'0'              null
);