use hr;
create table copyTable as select * from employees;
select * from copyTable;

-- 모든 사원의 봉급을 10%인상해보자.
select * from copyTable;
update copyTable set salary=salary * 1.1;

-- 2004년 이전에 들어온 모든 사원의 봉급을 10%인상해보자
update copyTable set salary=salary * 1.1 where hire_date < '2004-01-01';

-- 여러개 업데이트 : 2004년 이전에 들어온 모든 사원의 봉급을 10%인상, 전화번호 01011112222로 변경
update copyTable set salary=salary * 1.1,phone_number = '01011112222' where hire_date < '2004-01-01';

-- 사번이 100번인 사원의 봉급을 10%인상하고 전화번호 01011112222로 변경
update copyTable set salary=salary * 1.1,phone_number = '01011112222' where employee_id = 100;

-- 사원번호가 110 미만이 사원을 삭제해보자
delete from copyTable where employee_id < 110;

-- copyTable의 모든 사원데이터를 삭제해보자
delete from copyTable;