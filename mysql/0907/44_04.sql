-- create database book;
USE book;
DROP TABLE IF EXISTS record;
create table record(
	도서명 varchar(50) not null,
    저자 varchar(20) not null,
    대출일 date not null,
    반납예정일 date not null,
    실제반납일 date,
    연체료 int
);
insert into record(도서명,저자,대출일,반납예정일,실제반납일,연체료)
values('죄와 벌','톨스토이','2023-03-01','2023-03-15','2023-03-20',500);
insert into record(도서명,저자,대출일,반납예정일,실제반납일,연체료)
values('해리포터와 마법사의 돌','J.K.롤링','2023-04-10','2023-04-24','2023-04-23',0);
insert into record(도서명,저자,대출일,반납예정일,실제반납일,연체료)
values('반지의 제왕','J.R.R.톨킨','2023-05-15','2023-05-29','2023-05-29',0);
insert into record(도서명,저자,대출일,반납예정일)
values('빨간 머리 앤','L.M.몽고메리','2023-06-20','2023-07-04');
insert into record(도서명,저자,대출일,반납예정일)
values('산삼','박완서','2023-07-10','2023-07-24');

select * from record;