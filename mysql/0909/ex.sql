use scott_db;
-- 다음 문제를 scott 에서 찾아 풀어 보자. 다음을 join형태로 풀어보자.


-- 사원들의 이름과 사번을 출력해보자.
select ename, empno from emp;

-- job이 CLERK인 사원들의 이름과 부서명을 출력해 보자.
select emp.ename, dept.dname 
from emp,dept
where emp.deptno = dept.deptno and job = 'CLERK';

-- 연봉이 2600이상인 사원의 이름과 부서명을 출력해 보자.
select emp.ename, dept.dname
from emp,dept
where emp.deptno = dept.deptno and sal >= 2600;

-- 사원 이름과 급여와 급여등급(호봉)을 출력해 보자.
select emp.ename, emp.sal, salgrade.grade
from emp
join salgrade on emp.sal between salgrade.losal and salgrade.hisal;

-- 사원의 봉급과 상사의 봉급을 출력해 보자.
select sal from emp as 사원;
select sal from emp as 상사;
select 사원.sal,상사.sal
from emp 사원, emp 상사
where 사원.mgr = 상사.empno;

-- 사원번호와 관리자의 사원번호를 출력해보자. 단, 관리자가 없어도 출력해 보자.
select 사원.empno,상사.empno
from emp 사원 left join emp 상사
on 사원.mgr = 상사.empno;

-- 사원이름과 사원이 다니는 부서명을 출력해보자. 단, 사원이 존재하지 않는 부서는 부서명만 출력해 보자.
select emp.ename,dept.dname
from emp right join dept
on emp.deptno = dept.deptno;

-- 부서번호가 20인 사원의 사번,부서번호,부서위치를 출력해 보자.
select emp.empno,dept.deptno,dept.loc
from emp,dept
where emp.deptno = dept.deptno and emp.deptno = 20;

-- 다음을 서브 쿼리로 풀어보자.

-- JAMES 사원의 부서이름을 출력해보자.
select dname from dept
where deptno = (select deptno from emp where ename = "JAMES");

-- 평균급여보다 많이 받는 사원의 이름과 급여를 이름과 급여순으로 내림차순 정렬 하시오.
select ename, sal
from emp
where sal >(select avg(sal) from emp)
order by ename desc, sal desc;

-- 10번 부서의 최대 급여와 같은 급여를 받는 사원번호와 이름 출력
select empno, ename
from emp
where sal = (select max(sal) from emp where deptno = 10);

-- 20번 부서의 최대 급여보다 많이 받는 사원 번호와 이름을 출력해 보자.
select empno, ename
from emp
where sal > (select max(sal) from emp where deptno = 20);

-- BLAKE를 상사로가지는 사원정보를 출력하시오.
select *
from emp
where mgr = (select empno from emp where ename = "BLAKE");

-- 부하직원이 있는 사원 정보를 출력하시오.
select *
from emp
where empno in (select distinct mgr from emp where mgr is not null);

-- 부하직원이 없는 사원 정보를 출력하시오.
select *
from emp
where empno not in (select distinct mgr from emp where mgr is not null);