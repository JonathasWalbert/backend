create table orders(
    id bigint auto_increment not null,
    created_at DATETIME not null,
    owner_name varchar(255) not null,
    status varchar(30) not null,

    primary key (id)
);