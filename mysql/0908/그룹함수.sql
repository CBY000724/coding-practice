use hr;
select sum(salary) from employees;
-- 그룹 함수를 사용하면 일반 컬럼과 함께 사용할 수 없다
select sum(salary),avg(salary),salary from emploees;

-- 그룹함수 사용시 null
select count(*),count(ifnull(commission_pct,0)) from employees;