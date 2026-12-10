-- create database baseball;
use baseball;
drop table if exists score;
create table score(
	team_name varchar(10) not null,
    team_win varchar(2) not null,
    team_player varchar(10) not null,
    team_score int not null,
    play_date datetime not null,
    play_city varchar(10) not null,
    broadcast varchar(20) not null,
    site varchar(10) not null
);
insert into score(team_name,team_win,team_player,team_score,play_date,play_city,broadcast,site)
values('LG 트윈스','패','고우석',3,'2023-07-26 18:30:00','수원','KBS N SPORTS','네이버스포츠');
insert into score(team_name,team_win,team_player,team_score,play_date,play_city,broadcast,site)
values('kt wiz','승','손동현',4,'2023-07-26 18:30:00','수원','KBS N SPORTS','네이버스포츠');

select * from score;