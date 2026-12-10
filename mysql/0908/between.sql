use hr;

-- 연봉이 8000보다 같거나 많고 10000보다 같거나 작은 사원 정보를 출력해보자
select * from employees where salary between 8000 and 10000;

-- 연봉이 7000미만 이거나 10000초과인 사원 정보를 출력해보자
select * from employees where salary not between 7000 and 10000;

-- 사원의 이름이 E~G로 시작하는 사원정보를 출력해보자
select * from employees where first_name between 'E' and 'h' and first_name != 'H';

-- 사원의 입사일이 2004년 5월 20일 ~ 2007년 10월 9일 이전까지의 사원 정보를 출력해보자
select * from employees where hire_date between '2004-05-20' and '2007-10-08';