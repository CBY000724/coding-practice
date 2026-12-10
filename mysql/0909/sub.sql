use hr;
select country_id from countries
where region_id = 2;

select * from locations
where country_id in('AR','BR','CA','MX','US');

select * from locations
where country_id in(select country_id from countries where region_id = 2);

-- 지역 아이디가 1700인 부서들에서 일하는 사원 정보를 출력해보자
select * from employees
where department_id in(select department_id from departments where location_id = 1700);

-- 지역 아이디가 1700인 부서들에서 일하지않는 사원 정보를 출력해보자
select * from employees
where department_id not in(select department_id from departments where location_id = 1700);

-- 최대 급여를 받는 사원의 정보를 출력해보자
select * from employees
where salary = (select max(salary) from employees);

-- 평균보다 급여를 많이 받는 사원의 정보를 출력해보자
select * from employees
where salary > (select avg(salary) from employees);
