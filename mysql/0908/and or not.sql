show databases;
use hr;

-- 월급이 8000초과이면서 10000 미만인 사원의 정보를 출력해보자
select * from employees where salary >= 8000 and salary < 10000;

-- 월급이 7000이하 이거나 10000초과인 사원의 정보를 출력해 보자
select * from employees where salary <= 7000 or salary > 10000;

-- 부서가 80이 아닌 사원 정보를 출력해보자
select * from employees where department_id != 80;

-- 커미션을 받으면서 2008년 이전에 입사한 사원정보를 출력해보자
select * from employees where commission_pct is not null and hire_date < '2008-01-01';

-- 대륙 아이디가 1, 3, 4인 나라 정보를 출력해보자
select * from countries where region_id = 1 or region_id = 3 or region_id = 4;