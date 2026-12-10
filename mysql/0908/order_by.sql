use hr;
select * from employees order by employee_id asc; -- 오름차순
select * from employees order by employee_id desc; -- 내림차순

select employee_id, first_name, department_id from employees order by department_id asc, employee_id desc;

-- 부서번호가 오름차순으로 정렬 되도록 부서정보를 출력해보자
select * from departments order by department_id asc;

-- 봉급을 내림차 순으로 사원정보를 출력해 보자
select * from employees order by salary desc;

-- 알파벳 오름차 순으로 국가 이름을 정렬하여 국가정보를 출력해 보자
select * from countries order by country_name asc;

-- 퇴사일 오름차순으로 퇴사이력 데이터들을 출력해 보자. 퇴사일이 같을 때에는 입사일을 내림차순으로 정렬 하자
select * from job_history order by end_date asc, start_date desc;

-- 봉급을 내림차순으로 봉급이 같으면 커미션 비율을 오름차 순으로 정렬하여 사원정보를 출력해 보자.
select * from employees order by salary desc, commission_pct asc;