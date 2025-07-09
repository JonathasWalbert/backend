create table products(

    id bigint auto_increment not null,
    name varchar(255) not null,
    description varchar(255) not null,
    price decimal(10,2) not null,
    promotional_price decimal(10,2),
    category varchar(255) not null,
    image_url varchar(255),
    is_active boolean not null default true,

    primary key(id)
);