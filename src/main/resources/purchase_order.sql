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
create table airlines
(
    id          bigserial
        primary key,
    created_at  timestamp(6),
    customer    varchar(255) not null
        constraint airlines_customer_check
            check ((customer)::text = ANY (ARRAY [('AFL'::character varying)::text, ('SDM'::character varying)::text])),
    description varchar(255) not null,
    tail_number varchar(255) not null
        constraint uk_4i0affb85lm8ul7xqnc1fo7in
            unique
);
create table import_metadata
(
    id          serial
        primary key,
    last_import timestamp   not null,
    stock_name  varchar(10) not null
);
create table maintenance_projects
(
    id           bigserial
        primary key,
    created_at   timestamp(6),
    description  varchar(255) not null,
    end_date     timestamp(6) not null,
    project_name varchar(255) not null,
    start_date   timestamp(6) not null,
    updated_at   timestamp(6),
    airline_id   bigint       not null
        constraint fkidcfyn8ifl9docs914l1lker5
            references airlines
);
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
create table pick_slips
(
    pick_slip_id   bigserial
        primary key,
    actual_part_no varchar(50)      not null,
    batch_no       varchar(50),
    created_at     timestamp(6)     not null,
    owner          varchar(100),
    pick_slip_no   varchar(50)      not null,
    quantity       double precision not null,
    remarks        text,
    part_id        bigint           not null
        constraint fkhejhnk28b0agyq4tts24767yk
            references parts,
    project_id     bigint           not null
        constraint fkstqt7b0h8994txdw4t5v5ci1k
            references maintenance_projects
);
create table product_lists
(
    product_id bigint not null
        references products
            on delete cascade,
    list_name  varchar(255)
);

alter table product_lists
    owner to postgres;

create index idx_product_lists_product_id
    on product_lists (product_id);
create table products
(
    id          bigserial
        primary key,
    created_at  timestamp(6),
    description text,
    name        varchar(255) not null,
    updated_at  timestamp(6) default CURRENT_TIMESTAMP
);

alter table products
    owner to postgres;
create table purchase_order
(
    id             bigserial
        primary key,
    backorder      double precision,
    confirmed_date date,
    created_by     varchar(50),
    order_date     date,
    ext_order_no   varchar(100),
    order_no       varchar(50)  not null,
    part_no        varchar(100) not null,
    priority       varchar(20),
    responsible    varchar(50),
    shipment_no    varchar(50),
    target_date    date
);

alter table purchase_order
    owner to postgres;

create table stock_aflt
(
    id           bigserial
        primary key,
    part_number  varchar(50)                                       not null,
    expire_date  date,
    quantity     double precision                                  not null,
    measure_unit varchar(10)                                       not null,
    station      varchar(10)                                       not null,
    owner        varchar(50)                                       not null,
    store        varchar(10) default 'DEFAULT '::character varying not null
);
