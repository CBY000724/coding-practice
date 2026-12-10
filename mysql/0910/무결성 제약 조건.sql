create database pkTable;
use pkTable;
create table pkTable1(
	col1 int primary key,
    col2 int,
    col3 int
);
insert into pkTable1 values(1,1,1);
insert into pkTable1 values(2,1,1);
insert into pkTable1 values(2,3,4);
select * from pkTable1;

create table pkTable2(
	col1 int,
    col2 int,
    col3 int,
    primary key(col1,col2)
);
insert into pkTable2 values(1,1,1);
insert into pkTable2 values(2,1,1);
insert into pkTable2 values(2,3,4);
insert into pkTable2 values(2,3,6);
insert into pkTable2 values(1,1,6);
insert into pkTable2 values(1,2,4);
select * from pkTable2;

create table pkTable3(
    col1 int,
    col2 int,
    col3 int
);
alter table pkTable3 add primary key(col1,col2);
select * from pkTable3;

drop table pkTable2;
drop table pkTable1;
drop table fkTable1;

create table fkTable2(
    col1 int, 
    col2 int,
    col3 int primary key -- 컬럼 col3은 기본키가 된다.
);
create table fkTable1(
    col1 int primary key, -- 컬럼 col1은 기본키가 된다.
    col2 int,
    col3 int,
    foreign key (col3) references fkTable2(col3)
);

insert into fkTable1 values(1,1,1);
insert into fkTable1 values(2,1,1);
insert into fkTable1 values(2,1,1); -- pk 때문에 들어가지 않는다.
insert into fkTable1 values(4,1,5); -- fk 설정되어 있는데 fkTable2 col3에 5가 없으므로 들어가지 않는다.

insert into fkTable2 values(1,1,1);
insert into fkTable2 values(2,1,2);
insert into fkTable2 values(2,1,2); -- col3이 pk여서 제약조건 위배로 실행되지 않음


select * from fkTable1;
select * from fkTable2;

show create table fkTable1;
show variables like 'foreign_key_checks';

create table grade(
	GNo int primary key,
    GPrice int
);
create table box(
	BNo int primary key,
    BKind varchar(5),
    BName varchar(5),
    BArea varchar(5),
    GNo int,
    foreign key (GNo) references grade(GNo)
);
insert into grade values(1,30000);
insert into grade values(2,25000);
insert into grade values(3,20000);

insert into box values(1,'왕포도','김명천','번동',1);
insert into box values(2,'청포도','김진우','홍일동',3);
insert into box values(3,'청포도','김태수','쌍문동',2);
insert into box values(4,'왕포도','박지민','상계동',2);
insert into box values(5,'청포도','김명천','평창동',1);
insert into box values(6,'왕포도','김진우','오류동',3);
insert into box values(7,'왕포도','김태수','대림동',1);
insert into box values(8,'청포도','김태수','청담동',2);

select * from box;
select * from grade;

drop table box;
drop table grade;



