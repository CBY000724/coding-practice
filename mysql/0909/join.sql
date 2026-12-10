use emp;

CREATE TABLE BTable (
    BNO INT,
    BKind VARCHAR(30),
    BName VARCHAR(30),
    BArea VARCHAR(30),
    GNo INT
);

CREATE TABLE GTable (
    GNo INT,
    GPrice INT
);
insert into BTable values (1,'왕포도','김명천','번동',1);
insert into BTable values (2,'청포도','김진우','홍일동',3);
insert into BTable values (3,'청포도','김태수','쌍문동',2);
insert into BTable values (4,'왕포도','박지민','상계동',2);
insert into BTable values (5,'청포도','김명천','평창동',1);
insert into BTable values (6,'왕포도','김진우','오류동',3);
insert into BTable values (7,'왕포도','김태수','대림동',1);
insert into BTable values (8,'청포도','김태수','청담동',2);
insert into GTable values (1,'30000');
insert into GTable values (2,'25000');
insert into GTable values (3,'20000');

select * from BTable;
select * from GTable;
-- 크로스 조인: 두테이블에 데이터로 만들수있는 모든 데이터를 만든다
select * from BTable,GTable;
select BTable.bno,GTable.* from BTable,GTable;

select * from employees; -- 107
select * from departments; -- 27
select * from employees,departments;
select count(*) from employees,departments; -- 2889 = 107*27

-- 동등조인: 특정 컬럼이 같은 데이터만 출력
select * from BTable,GTable 
where BTable.GNo = GTable.GNo;
-- 포도상자 번호랑, 주인이름과 가격을 출력해보자
select BTable.BNO,BTable.BName,GTable.GPrice from BTable,GTable
where BTable.GNo = GTable.GNo;

use hr;
-- 모든 사원정보와 해당 사원의 부서 정보를 모두 출력해보자
select * from employees,departments
where employees.employee_id = departments.department_id;

-- 부서가 100인 사원의 이름과, 부서이름을 출력해보자
select employees.first_name,departments.department_name from employees,departments
where employees.department_id = departments.department_id and employees.department_id = 100;

-- 급여가 10000 이하인 사원의 사번,봉급과 부서이름을 사번으로 정렬하여 출력해보자
select employees.employee_id,employees.salary,departments.department_name 
from employees,departments
where employees.salary <= 10000
order by employee_id;

-- 국가별 대륙 정보를 출력해보시오
select * from countries;
select * from regions;
select * from countries,regions
where countries.region_id = regions.region_id;

-- 사원의 사번,봉급,직종 이름,해당 직종의 최소급여, 최대급여 정보를 출력해보자
select employees.employee_id,employees.salary,jobs.job_title,jobs.min_salary,jobs.max_salary
from employees,jobs
where employees.job_id = jobs.job_id;
-- ansi 표준
select employees.department_id,employees.first_name,department_name
from employees join departments
on employees.department_id =departments.department_id;

-- self 조인
select * from employees;

select * from employees as 사원;
select * from employees as 관리자;

-- 사원의 관리자 이름을 출력해보자
-- 사원 테이블과 관리자 테이블을 조인
-- 사원 테이블 manager_id가 관리자 테이블 employee_id
select 사원.employee_id,사원.first_name,관리자.employee_id,관리자.first_name
from employees 사원, employees 관리자
where 사원.manager_id = 관리자.employee_id;

-- 크로스 조인: 만들수 있는 모든 데이터를 만들어 보여준다
-- 동등 조인: 특정 컬럼을 만족하는 데이터만 출력
-- self 조인: 같은 테이블을 조인
-- outer join: 동등 조인으로 사라진 데이터를 null을 채워서 보여준다

select count(*) from employees;
select count(*) from employees,departments
where employees.department_id = departments.department_id;

select * from employees where department_id is null;

select count(*)
from employees e left join departments d
on e.department_id = d.department_id;

select count(*) from departments;
select count(distinct departments.department_id) from employees,departments
where employees.department_id = departments.department_id;

select *
from employees e right join departments d
on e.department_id = d.department_id
union
select *
from employees e left join departments d
on e.department_id = d.department_id;

select * from regions;
select * from countries;
select * from locations;

select * from regions,countries,locations
where regions.region_id = countries.region_id and countries.country_id = locations.country_id;