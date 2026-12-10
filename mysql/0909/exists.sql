use hr;
-- 10번 부서가 존재하면 모든 사원을 출력해 보자
select * from employees where exists(
select * from departments where department_id = 10);

-- 10번 부서가 존재하면 20번 부서의 사원을 출력해보자
select * from employees
where department_id = 20 and 
exists(select * from departments where department_id = 10);