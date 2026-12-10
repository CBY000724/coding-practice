use hr;
select department_id, avg(salary) from employees
group by department_id
having avg(salary) >= 50000;

select department_id 
from employees
where salary not between 1000 and 10000
group by department_id
having avg(salary) >= 8000
order by department_id desc;
