show databases;
use hr;
select database();
show tables;

select * from countries;

-- 회사와 관련있는 모든 대륙정보를 출력해보자
select * from regions;

-- 회사와 관련있는 부서가 존재하는 모든 지역정보를 출력해보자
select * from locations;

-- 회사관련 건물들의 거리 주소만 출력해보자
select street_address from locations;

-- 회사에 존재하는 모든 작업 아이디만 출력해보자
select department_id from departments;

-- 회사에 존재하는 모든 (직업)직무에 이름을 출력해보자
select job_title from jobs;

-- 모든 사원의 이름과 성을 출력해보자
select first_name, last_name from employees;

-- 사원의 사번과 이메일을 출력해보자
select employee_id, email from employees;

-- 직업 이력에 있는 사원들의 사번, 직업시작일, 직업종료일을 출력해보자
select employee_id, start_date, end_date from job_history;

-- 직업별 직업명, 최소, 최대 급여를 출력해보자
select job_title, min_salary, max_salary from jobs;

select employee_id from job_history;
select distinct employee_id from job_history;

select distinct job_id from employees;
select distinct manager_id from employees;

-- 봉급이 10000이상인 사원의 아이디와 이름과 봉급을 출력하시오
select employee_id,last_name,salary
from employees
where salary >= 10000;

-- 부서번호가 50인 사원 정보를 출력하시오
select *
from employees
where department_id = 50;

-- 직업 아이디가 'AC_MGR'인 직업정보를 출력해보자
select *
from jobs
where job_id = 'AC_MGR';

-- 직업 아이디가 'FI_ACCOUNT'이 아닌 직업 아이디 정보를 출력하시오
select job_id
from jobs
where job_id != 'FI_ACCOUNT';

-- 2003년 9월 17일 이후에 입사한 사원의 사번,고용일, 전화번호를 출력하시오.	
select employee_id,hire_date,phone_number
from employees
where hire_date > '2003-09-17';

-- 관리자가 없는 사원의 정보를 출력해보자
select * from employees where manager_id is null;

-- 커미션이 있는 사원의 정보를 출력해보자
select * from employees where commission_pct is not null;

-- 부서를 배정받지 못한 사원을 출력해보자.
select * from employees where department_id is null;

-- 커미션이 있는 사원중 봉급이 10000이상인 사원의 정보를 출력해보자.
-- where 절에 and 를 사용하여 두조건이 모두 맞을때만 동작하게 할 수 있다.
select * from employees
where commission_pct is not null and salary >= 10000;

select salary,salary+50, 10+10, '출력' from employees;

-- 사원의 봉급을 50 증가한 형태로 출력해보자
select salary,salary+50 from employees;

-- 사원의 현봉급보다 10%증가한 형태로 출력해보자
select salary,salary * 1.1 from employees;

-- 사원의 현봉급보다 2배증가한 형태로 출력해보자
select salary,salary*2 from employees;

select 10+10 as sum, '출력' str from employees;

-- 사원의 봉급을 50증가한 형태로 컬럼명을 upgradeSalary로 출력해보자
select salary,salary+50 as upgradeSalary from employees; -- as 생략가능

-- 사원의 현봉급보다 10%증가한 형태로 컬럼명을 upgradeSalary로 출력해보자
select salary,salary*1.1 upgradeSalary from employees;

select * from employees;

select concat(first_name,' ',last_name) as fullName from employees;

