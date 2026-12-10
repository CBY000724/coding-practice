use hr;
select * from employees;
-- 모든 사원 커미션을 1% 인상
-- ifnull
select commission_pct,commission_pct+1,ifnull(commission_pct,0),ifnull(commission_pct,0)+1
from employees;

-- if
select commission_pct,if(commission_pct > 0.2,'커미션이 있음','커미션이 없음') as commission 
from employees;
select commission_pct,if(commission_pct > 0.2,commission_pct,'커미션이 없음') as commission 
from employees;
select commission_pct,if(commission_pct is not null,commission_pct,'커미션이 없음') as commission 
from employees;
select commission_pct,if(commission_pct is not null,commission_pct,0)+1 as commission 
from employees;
select commission_pct,if(commission_pct is not null,commission_pct,0)+1 commission 
from employees;

-- 사원의 봉급과 커미션 비율을 이용하여 사원이 1년 동안 받는 전체 금액을 구해보자. 상위 3가지 방법을 이용해서 풀어보자. 
-- 봉급 salary는 월급에 해당하고 커미션은 1년간 받은 월급에 커미션 비율로 받는다.
select salary, ifnull(commission_pct,0),salary*12 + ifnull(commission_pct,0)*12 from employees;
select salary, if(commission_pct is not null,commission_pct,0), 
salary*12 + salary*12*if(commission_pct is not null,commission_pct,0)
as annual_salary from employees;
select salary, (case when commission_pct is null then 0 else commission_pct end),
salary*12+ salary*12*(case when commission_pct is null then 0 else commission_pct end) as annual_salary
from employees;

-- 커미션을 받으면 yes 없으면 no가 출력 되도록 isCommition컬럼을 만들어 보자. 상위 3가지 방법을 이용해서 풀어보자.
select ifnull(cast(commission_pct as char),'no') as isCommition from employees;
select if(commission_pct is not null,'yes','no') isCommition from employees;
select (case when commission_pct is null then 'no' else 'yes' end) isCommition from employees;


