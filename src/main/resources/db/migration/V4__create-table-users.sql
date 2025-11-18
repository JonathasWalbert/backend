create table users(

    id bigint not null auto_increment,
    email varchar(100) not null,
    password varchar(255) not null,
    name varchar(100) not null,
    lastname varchar(100) not null,
    role varchar(50) not null,

    primary key(id)
);