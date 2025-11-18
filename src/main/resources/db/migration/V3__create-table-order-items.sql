create table item_orders (
    id bigint not null auto_increment,
    order_id bigint not null,
    product_id bigint not null,
    quantity int not null,
    primary key (id),
    foreign key (order_id) references orders(id),
    foreign key (product_id) references products(id)
);