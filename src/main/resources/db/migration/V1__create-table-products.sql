create table products(

    id bigint auto_increment not null,
    name varchar(255) not null,
    description varchar(255) not null,
    price decimal(10,2) not null,
    promotional_price decimal(10,2),
    size varchar(50) not null,
    colors varchar(255) not null,
    category varchar(255) not null,
    quantity int not null default 0,
    image_url varchar(255),
    is_active boolean not null,
    is_promotional boolean not null,

    primary key(id)
);