use hr;
select employees.first_name,departments.department_name from employees,departments
where employees.department_id = departments.department_id;

drop view view_ed;
create view view_ed as 
select employees.first_name,departments.department_name from employees,departments
where employees.department_id = departments.department_id;

show tables;

select * from view_ed;
select first_name from view_ed;