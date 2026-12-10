-- 사원의 모든 정보 출력
select * from emp;

-- 부서의 모든 정보 출력
select * from dept;

-- 사원 테이블의 구조 조회
DESC emp;

-- 사원번호,이름 조회
select empno, ename from emp;

-- 사원명, 급여, 입사일자 조회
select ename, sal, hiredate from emp;

-- 이름과 연봉 조회
select ename, sal from emp;

-- sal은 월급이다 연봉을 구하고 컬럼명을 Annsal로 바꾸자
select sal*12 as Annsal from emp;

-- 옆 컬럼과 같이 출력하시오
select concat(ename,'is a',job) from emp;

-- 부서번호 출력
select deptno from emp;

-- 부서번호의 종류 출력
select distinct deptno from emp;

-- 직급 출력
select job from emp;

-- 직급의 종류 출력
select distinct job from emp;

-- 부서번호가 10번인 사원에 관한 정보
select * from emp
where deptno = 10;

-- 급여가 2000이상 되는 사람을 출력
select * from emp
where sal >= 2000;

-- 이름이 'JAMES'인 사원의 번호와 이름 조회
select empno,ename from emp
where ename = 'JAMES';

-- 입사일이 82년 이후인 사원의 이름과 입사일 조회
select ename,hiredate 
from emp
where hiredate > '1982-12-31';

-- 부서번호가 10번이고 job이 'CLERK'인 사원의 이름,번호,job,부서번호 조회
select ename,empno,job,deptno
from emp
where deptno = 10 and job = 'CLERK';

-- 입사일이 82년 이후이거나 job이 ‘MANAGER’인 사원의 이름과 입사일 조회
select ename,hiredate
from emp
where hiredate > '1982-12-31' or job = 'MANAGER';

-- 부서번호가 10 번이 아닌 사원의 번호, 이름, 부서번호 조회
select empno,ename,deptno
from emp
where deptno != 10;

-- 이름이 'J'로 시작하는 사원의 번호와 이름 조회
select empno,ename
from emp
where ename like 'J%';

-- 이름에 'A'가 들어가는 사원의 번호와 이름 조회
select empno,ename
from emp
where ename like '%A%';

-- 이름이 'N'으로 끝나는 사원의 번호와 이름 조회
select empno,ename
from emp
where ename like '%N';

-- 이름에 'A'가 포함되지 않은 사원의 번호, 이름 조회
select empno,ename
from emp
where ename not like '%A%';

-- 이름에 두번째 문자가 'A'인 사원의 번호와 이름 조회
select empno,ename
from emp
where ename like '_A%';

-- 커미션이 300, 500 또는 1400인 사원의 번호,이름,커미션 조회
select empno,ename,comm
from emp
where comm in(300,500,1400);

-- 커미션이 300,500,1400이 아닌 사원의 번호,이름,커미션 조회
select empno,ename,comm
from emp
where comm not in(300,500,1400);

-- 급여가 500이상, 4000이하인 사원의 번호, 이름, 급여조회
select empno,ename,sal
from emp
where sal between 500 and 4000;

-- 급여가 500에서 4000사이가 아닌 사원의 번호,이름,급여조회
select empno,ename,sal
from emp
where sal < 500 or sal > 4000;

-- 이름에 'A'가 포함되지 않은 사원의 번호,이름 조회
select empno,ename
from emp
where ename not like '%A%';

-- 상사가 없는 사원의 이름과 상사조회
select ename,mgr
from emp
where mgr is null;

-- 상사가 있는 사원의 이름과 상사조회
select ename,mgr
from emp
where mgr is not null;

-- 급여순으로 사원번호,이름,급여 조회
select empno,ename,sal
from emp
order by sal asc;

-- 급여가 큰 순서대로 사원번호,이름,급여 조회
select empno,ename,sal
from emp
order by sal desc;

-- 이름의 알파벳순으로 번호,이름,급여 조회
select empno,ename,sal
from emp
order by ename asc;

-- 입사일이 오래된 순으로 번호,이름,입사일 조회
select empno,ename,hiredate
from emp
order by hiredate asc;

-- 급여는 많은순, 이름은 알파벳순으로 정렬하여 번호,급여,이름조회
select empno,ename,sal
from emp
order by sal desc, ename asc;

-- 소수점이하 세째자리에서 반올림해서 둘째자리까지 나타냄
select round(10.2134,2);

-- 소수점 0번째자리에서 반올림해서 첫째자리까지 나타냄
select round(10.1523,-1);

-- 소수점둘째자리까지 나타내고 그 아래는 버림
select truncate(10.34543,2);

-- 급여를 100으로 나눈 나머지 조회
select mod(sal,100) from emp;

-- 직원들 중 사번이 홀수인 직원 조회
select *
from emp
where mod(empno,2) != 0;

-- 문자열을 모두 대문자로 변경하여 조회
select upper('Welcome to Oracle 10g');

-- 사원명을 대문자로 변경 조회
select upper(ename) from emp;

-- 문자열을 모두 소문자로 변경하여 조회
select lower('Welcome to Oracle 10g');

-- 사원명을 소문자로 변경 조회
select lower(ename) from emp;

-- 문자열의 길이 조회
select length('Welcome to Oracle 10g');

-- 사원명과 사원명의 길이 조회
select ename,length(ename) from emp;

-- 문자열에서 o를 세번째부터 두번째나오는 위치 조회
select locate('o','Welcome to Oracle 10g',3);

-- 문자열에서 o가 나오는 위치 조회
select locate('o','Welcome to Oracle 10g');

-- 사원명에서 'A'자가 나오는 위치 조회
select locate('A', ename) from emp;

-- 문자열에서 네번째부터 세개조회
select substr('Welcome to Oracle 10g',4,3);

-- 사번, 입사일, 입사년도 조회
select substr(hiredate,1,4),substr(hiredate,6,6),empno from emp;

-- 이름의 뒤에서 세번째부터 두 글자 조회
select substr(ename,-3,2) from emp;

-- 20자리의 문자열에 오른쪽정렬하고 왼쪽부터 빈곳에 #로 채움
select lpad('abc',20,'#');

-- 20자리의 문자열에 왼쪽정렬하고 오른쪽부터 빈곳에 #로 채움
select rpad('abc',20,'#');

-- 문자열 왼쪽의 공백 삭제
select ltrim('      abcde');

-- 문자열 오른쪽의 공백 삭제
select rtrim('abcd            ');

-- 문자열 양쪽의 'A'삭제
select trim(both 'A' from 'ABCDA');

-- 사원명이 Smith인 사람 검색
select *
from emp
where ename = upper('Smith');

-- 이름의 세번째 자리가 'R'인 사원 검색
select *
from emp
where ename like '__R%';

-- 이름의 끝자리가 'N'인 사원 검색
select *
from emp
where ename like '%N';

-- 두문자열 결합
select concat('abc','def');

-- 87년도에 입사한 사원 검색
select *
from emp
where substr(hiredate,3,2) = '87';

-- 직원 이름이 5글자인 직원 이름 소문자와 입사일. 급여 검색
select lower(ename),hiredate,sal
from emp
where ename like '_____';

-- 오늘 날짜 조회
select sysdate();

-- 어제 날짜 조회
select date_add(sysdate(), interval -1 day);

-- 직원의 이름,입사일,근무일수 조회
select ename,hiredate,timestampdiff(day,hiredate,sysdate()) from emp;

-- 직원의 근무 개월수 조회
select timestampdiff(month,hiredate,sysdate()) from emp;

-- 입사일에서 6개월이 지난 날짜 조회
select date_add(hiredate, interval 6 month) from emp;

-- 입사일 달이 마지막 날 조회
select last_day(hiredate) from emp;

-- 2006년 1월 1일부터 현재까지 경과된 일수 조회
select timestampdiff(day,'2006-01-01',sysdate());

-- 이름,급여,커미션, 커미션을 합한 연봉을 조회
select ename,sal,comm,sal*12 + ifnull(comm,0) from emp;

-- 상사가 없으면 'CEO'로 변경하여 출력
select ename, ifnull(mgr,'CEO') from emp;

-- 부서번호가 10 이면 ‘accounting’, 20 이면 ‘research’, 
-- 30 이면 ‘sales’, 40이면 ‘operations’의 부서명을 DNAME으로 하여 
-- 이름, 부서번호, 부서명 조회
select ename,empno,
(case when deptno = 10 then 'accounting'
when deptno = 20 then 'research'
when deptno = 30 then 'sales'
when deptno = 40 then 'operations' 
end)as dname 
from emp;

-- 직급이 ‘MANAGER’이면 15%, ‘CLERK’이면 5%인상하여 ‘Up Sal’로 하여 이름, 직급, ‘Up Sal ‘조회
select ename,job,
(case when job = "MANAGER" then sal*1.15
when job = "CLERK" then sal*1.05
else sal
end)as Up_Sal
from emp;

-- 직원 총 수와 커미션을 받는 사원의 수 조회
select count(*) from emp;
select count(*)
from emp
where comm is not null;

-- 10번 부서의 커미션을 받는 사원의 수 조회
select count(*)
from emp
where comm is not null and deptno = 10;

-- 직책의 종류 조회
select count(distinct job) from emp;

-- 영업사원들이 급여 총액과 평균 조회
select sum(sal), avg(sal) from emp;

-- 사원 총수와 커미션의 평균 조회
select count(*), avg(ifnull(comm,0)) from emp;

-- 사원 총수와 커미션의 합, 커미션받는 사원수, 커미션의 전사원 평균 조회
select sum(ifnull(comm,0)),count(comm),avg(ifnull(comm,0)) from emp;

-- 사원 급여중 최대값 최소값 조회
select max(sal), min(sal) from emp;

-- 사원이름,입사일이 최대값과 최소값 조회
select max(hiredate), min(hiredate) from emp;

-- 부서별 급여 합 조회
select sum(sal)
from emp
group by deptno;

-- 부서별 평균 급여 조회
select avg(sal)
from emp
group by deptno;

-- 부서별 커미션을 받는 사원들이 수를 계산
select count(comm)
from emp
group by deptno;

-- 부서별 최대 급여와 최소 급여를 산출
select max(sal), min(sal)
from emp
group by deptno;

-- 부서별 평균 급여가 2000이상인 부서번호와 평균급여 산출
select deptno, avg(sal)
from emp
group by deptno
having avg(sal) >= 2000;

-- 1000 이상의 급여를 받는 사원들이 부서별 평균 급여가 2000 이상인 부서 번호와 평균 급여 출력
select deptno, avg(sal)
from emp
where sal >= 1000
group by deptno
having avg(sal) >= 2000;

-- 사원명과 부서명 조회
select emp.ename,dept.dname
from emp,dept
where emp.deptno = dept.deptno;

-- 이름이 'SCOTT'인 사원의 이름과 부서명 조회
select emp.ename, dept.dname
from emp,dept
where emp.deptno = dept.deptno and ename = 'SCOTT';

-- 연봉이 3000이상인 사람의 이름과 부서명
select emp.ename, dept.dname
from emp,dept
where emp.deptno = dept.deptno and sal >= 3000;

-- 사원의 이름가 상사의 이름 조회
select * from emp as 사원;
select * from emp as 상사;
select 사원.ename, 상사.ename
from emp 사원, emp 상사
where 사원.mgr = 상사.empno;

-- 매니저가 없어도 출력하시오
select 사원.ename, 상사.ename
from emp 사원 left join emp 상사
on 사원.mgr = 상사.empno;

-- Jones 가 있는 부서의 이름 조회
select deptno
from emp
where ename = 'JONES';

-- 10번 부서에서 근무하는 사원의 이름과 부서명 출력
select emp.ename, dept.dname
from emp,dept
where emp.deptno = dept.deptno and dept.deptno = 10;

-- 평균급여보다 많이 바는 사원의 이름과 급여 출력
select ename, sal
from emp
where sal >(select avg(sal) from emp);

-- 평균급여보다 많이 받는 사원의 이름과 급여를 고액순으로 출력
select ename, sal
from emp
where sal > (select avg(sal) from emp)
order by sal desc;

-- 10번 부서의 최대급여와 같은 급여를 받는 사원번호와 이름 출력
select empno, ename
from emp
where sal = (select max(sal) from emp where deptno = 10);

-- A 나 B로 시작하는 이름을 가진 사원과 같은 부서 사원의 이름, 입사일, 부서번호  출력
select ename,hiredate,deptno
from emp
where deptno in(select distinct deptno from emp where ename like 'A%' or ename like 'B%');

