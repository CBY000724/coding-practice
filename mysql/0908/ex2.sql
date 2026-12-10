use scott_db;
-- 각 부서이름의 길이를 출력하시오.
select length(dname) from dept;

-- 사원 이름의 길이가 6이상인 사원의 수를 출력해보자.
select count(dname) from dept
where length(dname) >= 6;

-- 사원의 이름을 소문자로 출력하시오.
select lower(ename) from emp;

-- 다음날 날짜를 출력해보자.
select date_add(now(), interval 1 day);

-- 사원의 근무 년수,월수,일수를 출력해 보자.
select timestampdiff(year,hiredate,now()) from emp;
select timestampdiff(month,hiredate,now()) from emp;
select timestampdiff(day,hiredate,now()) from emp;

-- 사원들의 입사일로 부터 1년 6개월이 지난 날을 출력해 보자.
select date_add(hiredate, interval 18 month) from emp;

-- 입사일 달의 마지막 날을 출력해보자.
select last_day(hiredate) from emp;

-- 오늘부터 3개월후 돌아오는 토요일 날짜를 출력해 보자.
SELECT DATE_ADD(
    DATE_ADD(CURDATE(), INTERVAL 3 MONTH),
    INTERVAL (5 - WEEKDAY(DATE_ADD(CURDATE(), INTERVAL 3 MONTH)) + 7) % 7 DAY
) AS '3개월 후 토요일';

-- 현재 시간 객체를 ‘XXXX-xX-XX XX:XX:XX’은 문자열로 출력해 보자.
select date_format(now(), '%Y-%m-%d %H:%i:%s');

-- ‘2020-6-7  22:12:11’를 시간 데이터로 만들어 출력해 보자.
SELECT STR_TO_DATE('2020-6-7 22:12:11', '%Y-%c-%e %H:%i:%s');

-- 20번 부서의 커미션을 받는 사원의수를 출력해 보자.
select count(*)
from emp
where comm is not null and deptno = 20;

-- job이 CLERK인 사원의 평균 급여를 출력해 보자.
select avg(sal)
from emp
where job = "CLERK";

-- 사원들이 받는 커미션의 총합을 출력해보자.
select sum(ifnull(comm,0))
from emp;

-- 사원들이 받는 최대 최소 월급을 출력해 보자. 
select max(sal),min(sal)
from emp;

-- 부서별 급여 평균을 구해보자.
select deptno,avg(sal)
from emp
group by deptno;

-- 부서별 커미션을 받는 사원의 수를 출력해보자.
select deptno,count(*)
from emp
group by deptno;

-- 급여가 2000이상인 부서별 사원수를 출력해 보자.
select deptno,count(*)
from emp
where sal >= 2000
group by deptno;

-- 부서별 평균 급여가 1700이상인 부서번호와 평균급여를 출력하시오.
select deptno, avg(sal)
from emp
group by deptno
having avg(sal) >= 1700
order by deptno asc;

-- 1200이상의 급여를 받는 사원들의 부서별 평균 급여가 1900이상인 부서번호와 평균급여를 출력하시오.
select deptno, avg(sal)
from emp
where sal >= 1200
group by deptno
having avg(sal) >= 1900
order by deptno asc;

-- 직책이 PRESIDENT 가 아닌 사원에 대한 부서별 급여 합이 6000이상인 부서와 급여합을 출력 하시오.
select deptno, sum(sal)
from emp
where job != 'PRESIDENT'
group by deptno
having sum(sal) >= 6000
order by deptno asc;

-- 20과 30 부서에서 최대 급여를 받는 사람의 최대 급여를 출력해 보자.
select deptno, max(sal)
from emp
where deptno in(20,30)
group by deptno
order by deptno asc;
