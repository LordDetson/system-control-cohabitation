create sequence hibernate_sequence start 1 increment 1;
create table address
(
    id                int8        not null,
    area              varchar(50) not null,
    city              varchar(50) not null,
    country           varchar(50) not null,
    downstairs_number int2        not null,
    floor_number      int2        not null,
    house_number      int2        not null,
    hull_symbol       varchar(3),
    postcode          varchar(50) not null,
    room_number       int2        not null,
    street            varchar(50) not null,
    primary key (id)
);
create table apartment
(
    id         int8 not null,
    address_id int8 not null,
    primary key (id)
);
create table apartment_cohabitant
(
    apartment_id int8 not null,
    user_id      int8 not null,
    primary key (apartment_id, user_id)
);
create table apartment_manager
(
    apartment_id int8 not null,
    user_id      int8 not null,
    primary key (apartment_id, user_id)
);
create table product
(
    id            uuid         not null,
    cost          varchar(255) not null,
    name          varchar(50)  not null,
    purchase_date date         not null,
    quantity      int2         not null,
    user_id       int8         not null,
    primary key (id)
);
create table product_owner
(
    product_id uuid not null,
    user_id    int8 not null
);
create table t_user
(
    id         int8         not null,
    currency   varchar(3) not null,
    email      varchar(256) not null,
    first_name varchar(50)  not null,
    last_name  varchar(50)  not null,
    password   varchar(255) not null,
    username   varchar(50)  not null,
    primary key (id)
);
create table user_role
(
    user_id int8 not null,
    roles   varchar(255)
);
alter table t_user
    add constraint UK_USERNAME unique (username);
alter table apartment
    add constraint FK_APARTMENT_ADDRESS_ID foreign key (address_id) references address;
alter table apartment_cohabitant
    add constraint FK_APARTMENT_COHABITANT_USER_ID foreign key (user_id) references t_user;
alter table apartment_cohabitant
    add constraint FK_APARTMENT_COHABITANT_APARTMENT_ID foreign key (apartment_id) references apartment;
alter table apartment_manager
    add constraint FK_APARTMENT_MANAGER_USER_ID foreign key (user_id) references t_user;
alter table apartment_manager
    add constraint FK_APARTMENT_MANAGER_APARTMENT_ID foreign key (apartment_id) references apartment;
alter table product
    add constraint FK_PRODUCT_USER_ID foreign key (user_id) references t_user;
alter table product_owner
    add constraint FK_PRODUCT_OWNER_USER_ID foreign key (user_id) references t_user;
alter table product_owner
    add constraint FK_PRODUCT_OWNER_PRODUCT_ID foreign key (product_id) references product;
alter table user_role
    add constraint FK_USER_ROLE_USER_ID foreign key (user_id) references t_user;
