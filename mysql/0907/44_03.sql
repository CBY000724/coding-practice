create database chemistry;
create table chemical(
	화학물질명 varchar(20) not null,
    재고량_kg int not null,
    최소재고량_kg int not null,
    입고일자 date not null
);
insert into chemical(화학물질명,재고량_kg,최소재고량_kg,입고일자)
values('아세트산',500,100,'2023-03-15');
insert into chemical(화학물질명,재고량_kg,최소재고량_kg,입고일자)
values('수산화나트륨',300,50,'2023-04-20');
insert into chemical(화학물질명,재고량_kg,최소재고량_kg,입고일자)
values('황산',200,80,'2023-05-10');
insert into chemical(화학물질명,재고량_kg,최소재고량_kg,입고일자)
values('염화칼슘',400,120,'2023-06-05');
insert into chemical(화학물질명,재고량_kg,최소재고량_kg,입고일자)
values('염산',600,200,'2023-07-08');

select * from chemical;