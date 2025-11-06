


select * from enrollments;
create table if not exists enrollments(
c_id varchar(10) not null,
s_id varchar(50) not null
);

create database coursedb;
use coursedb;
select * from event;
drop database coursedb;

create table if not exists event(
c_id varchar(10) primary key,
c_name varchar(50) not null,
credit int(3) not null
);

insert into event (c_id, c_name, credit) values
('c101', 'Introduction to Programming', 4),
('c102', 'Data Structures', 3),
('c103', 'Database Management Systems', 3),
('c104', 'Operating Systems', 4),
('c105', 'Computer Networks', 3);



-- Sample values




use studentdb;
select * from attendee;