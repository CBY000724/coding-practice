-- create database song;
use song;
drop table if exists newjeans;
create table newjeans(
	album varchar(50) not null,
    singer varchar(20) not null,
    release_date date not null,
    genre varchar(10) not null,
    publisher varchar(20) not null,
    agency varchar(20) not null
);
insert into newjeans(album,singer,release_date,genre,publisher,agency)
values("NewJeans 2nd EP 'Get up'",'NewJeans','2023-07-21','댄스','YG PLUS','ADOR');

select * from newjeans;