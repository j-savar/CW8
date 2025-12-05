create table address
(
    id serial
        constraint address_pk
            primary key,
    city varchar(25),
    neighborhood varchar(50),
    postal_code varchar(10),
    user_id integer not null
        unique
        references users
);
create table users
(
    id serial
        constraint users_pk
            primary key,
    firstname varchar(25),
    lastname varchar(25)
);