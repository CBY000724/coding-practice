use hr;
-- 부서가 80, 50, null인 사원정보를 출력해보자
select * from employees where department_id in (50,80,null); -- null 출력 안됨
select * from employees where department_id in (50,80) or department_id is null;