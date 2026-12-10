-- create database phone;
use phone;
drop table if exists smartphone;
create table smartphone(
	model_name varchar(20) not null,
    volume int not null,
    price int not null,
    screen_size decimal(5,2) not null,
    release_date date not null
);
insert into smartphone(model_name,volume,price,screen_size,release_date)
values('삼성 갤럭시 S9',4,800000,5.8,'2018-02-25');
insert into smartphone(model_name,volume,price,screen_size,release_date)
values('삼성 갤럭시 S10',6,1000000,6.1,'2019-02-20');

select * from smartphone;