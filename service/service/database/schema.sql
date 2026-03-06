## Database iShop Products
create database ishop_products;

create table products (
	id serial not null primary key,
	name varchar(100) not null,
	unit_price decimal(16,2) not null
);

select * from products;
#############################

## Database iShop Orders
create database ishop_orders;

create table orders (
	id serial not null primary key,
	client_id bigint not null,
	order_date timestamp not null default now(),
	payment_key text,
	observations text,
	status varchar(20) check( status in ('COMPLETED', 'PAID', 'INVOICED', 'SHIPPED', 'PAYMENT_ERROR', 'PREPARING_SHIPMENT')),
	total decimal(16,2) not null,
	tracking_id varchar(255),
	url_nf text

);

create table order_item (
	id serial not null primary key,
	order_id bigint not null references orders(id),
	product_id bigint not null,
	amount int not null,
	unit_price decimal(16,2)
);

#############################

## Database iShop Customers
create database ishop_customers;

create table customers (
	id serial not null primary key,
	name varchar(150) not null,
	document char(11) not null,
	street varchar(100),
	house_number varchar(100),
	neighborhood varchar(100),
	email varchar(150),
	cellphone varchar(20)
);
#############################