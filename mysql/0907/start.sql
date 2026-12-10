show databases;

create database emp;

select database();
show databases;

use emp;
select database();
drop table employees;
create table employees(
	emp_id int auto_increment primary key,
    emp_name varchar(50) not null,
    salary decimal(8,2) not null,
    hire_date date not null,
    created_at datetime default current_timestamp
);
show tables;
select * from employees;
desc employees;
show create table employees;

insert into employees (emp_name,salary,hire_date,created_at)
values('홍길동',4500.50,'2026-04-15',now());
insert into employees (emp_name,salary,hire_date)
values('홍길수',3500.50,'2026-05-15');
insert into employees (emp_name,salary,hire_date,created_at)
values('홍길동1',5500.50,'2026-04-15','2025-03-15 14:30:00');
insert into employees (emp_name,salary,hire_date,created_at)
values('홍길동',4500.50,'2026-04-15',STR_TO_DATE('2026/03/15 14:30:00', '%Y/%m/%d %H:%i:%s'));

select * from employees;
select emp_id,emp_name from employees;
select * from employees
where salary >= 4000;
select * from employees
where emp_name = '홍길동1';
select emp_id,emp_name,salary from employees
where salary >= 4000;

update employees
set salary = 5000
where emp_id = 2;

select * from employees;

delete from employees
where emp_id = 2;