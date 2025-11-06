create schema if not exists coursedb;
use coursedb;
create table if not exists event(
c_id varchar(10) primary key,
c_name varchar(50) not null,
credit int(3) not null
);

select *from event;

insert into event (c_id, c_name, credit) values
('c101', 'Introduction to Programming', 4),
('c102', 'Data Structures', 3),
('c103', 'Database Management Systems', 3),
('c104', 'Operating Systems', 4),
('c105', 'Computer Networks', 3);