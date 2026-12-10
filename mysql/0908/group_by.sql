use hr;
select * from employees;
select department_id,max(salary),count(*) from employees
group by department_id;

select department_id,avg(ifnull(commission_pct,0)) from employees 
group by department_id;

select department_id,avg(salary) from employees where department_id < 100
group by department_id;