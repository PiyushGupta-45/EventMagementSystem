create schema if not exists teacherdb;
use teacherdb;
create table if not exists organizer(
t_id varchar(10) primary key,
t_name varchar(50) not null
);

select *from organizer;

insert into organizer (t_id,t_name) values
('t101','random guy'),
('t102','random guy2');