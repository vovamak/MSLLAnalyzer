-- auto-generated definition
create table purchase_order
(
    id             bigserial
        primary key,
    order_no       varchar(50)  not null,
    ext_order_no   varchar(100),
    order_date     date,
    part_no        varchar(100) not null,
    backorder      integer,
    shipment_no    varchar(50),
    target_date    date,
    confirmed_date date,
    priority       varchar(20),
    responsible    varchar(50),
    created_by     varchar(50)
);

alter table purchase_order
    owner to postgres;
--
create table parts
(
    part_id         bigserial
        primary key,
    description     text,
    measure_unit    varchar(20) not null,
    primary_part_no varchar(50) not null
        constraint uk_ly417ch7sdob43req2h8luhw0
            unique,
    product_id      bigint
        constraint fk7rxldubj87vhx91qplw8nyasn
            references products
);

-- Таблица продуктов
CREATE TABLE product (
                         id BIGSERIAL PRIMARY KEY,
                         product_code VARCHAR(50) NOT NULL UNIQUE,
                         description VARCHAR(500),
                         category VARCHAR(50)
);

-- Таблица списков продуктов
CREATE TABLE product_lists (
                               product_id BIGINT NOT NULL REFERENCES product(id) ON DELETE CASCADE,
                               list_name VARCHAR(50) NOT NULL,
                               PRIMARY KEY (product_id, list_name)
);