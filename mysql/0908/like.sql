use hr;
-- 전화번호가 011로 시작하는 사원정보를 출력해보자
select * from employees where phone_number like '011%';

-- 이메일 주소 앞에서 3번째 문자가 E인 사원정보를 출력해보자
select * from employees where email like '__E%';

-- job title에 'Account'가 들어가 있는 직업정보를 출력해보자
select * from jobs where job_title like '%Account%';

-- 전화번호에 .1343.이 들어가지 않은 모든 사용자를 출력해보자
select * from employees where phone_number not like '%.1343.%';

-- 이름에 알파벳 a,A가 들어있는 사원정보
select * from employees where first_name like '%a%' or first_name like '%A%';