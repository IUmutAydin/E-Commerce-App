create table if not exists category
(
    id integer not null primary key generated always as identity,
    name varchar(255),
    description varchar(255)
);

create table if not exists product
(
    id integer not null primary key generated always as identity,
    name varchar(255),
    description varchar(255),
    available_quantity double precision,
    price numeric(19,2),
    category_id integer,
    FOREIGN KEY(category_id) REFERENCES category(id)
);
