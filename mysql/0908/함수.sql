use hr;
select 1+1;
select 1+1 from employees;

select now();

select abs(-2.4);

select floor(5.32432);
select floor(-5.435435);

select round(5.67,1);

select truncate(5.678,2);
select truncate(-5.678,2);

select mod(10,3);
select 10%3;

select lower('Hello');
select upper('hello');

select concat('hello',' ','World','!');
select concat_ws('-','2006','09','08');

select substr('hello world',7,4);
select substring('hello world',7);

select length('안녕');
select length('abc');
select length('123');
select length('안녕abc');

select char_length('안녕');

select trim('	hello	');
select ltrim('    hello');
select rtrim('hello     ');
select trim(both 'x' from 'xxxHelloxxx');

select instr('hello world','o');

select now();
select sysdate();
select curdate();
select curtime();

select timestampdiff(month,'2026-01-01','2026-09-09');
select timestampdiff(day,'2026-01-01','2026-09-09');

select date_add('2026-09-08',interval -3 month);

select last_day('2026-02-08');

select date_format('2026-09-08','%y-%m-%d');
select date_format('2026-09-08','%W,%D,%Y');

select format(1234567.89,2);
select 1234567.89;

select cast(123.45 as char);
select cast(123.45 as decimal(10,2));

select str_to_date('2026-09-08','%Y-%m-%d');

select cast('123.45' as decimal(10,2));
select cast('123' as signed);