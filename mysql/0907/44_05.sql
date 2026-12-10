-- create database cus;
use cus;
drop table if exists record2;
create table record2(
	주문번호 int not null,
    고객명 varchar(10) not null,
    주문일 date not null,
    상품명 varchar(10) not null,
    수량 int not null,
    상품가격 int not null,
    주문금액 int not null
);
insert into record2(주문번호,고객명,주문일,상품명,수량,상품가격,주문금액)
values(2023001,'홍길동','2023-03-05','노트북',1,1200000,1200000);
insert into record2(주문번호,고객명,주문일,상품명,수량,상품가격,주문금액)
values(2023002,'김영희','2023-03-08','스마트폰',2,800000,1600000);
insert into record2(주문번호,고객명,주문일,상품명,수량,상품가격,주문금액)
values(2023003,'박철수','2023-03-15','헤드폰',3,150000,450000);
insert into record2(주문번호,고객명,주문일,상품명,수량,상품가격,주문금액)
values(2023004,'이지훈','2023-03-20','마우스',1,30000,30000);
insert into record2(주문번호,고객명,주문일,상품명,수량,상품가격,주문금액)
values(2023005,'김민지','2023-03-25','키보드',1,50000,50000);

select * from record2;