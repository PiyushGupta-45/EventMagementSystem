create database enrollmentdb;
use enrollmentdb;
create table if not exists registration(
  c_id varchar(10) not null,
  s_id varchar(50) not null
);

select * from registration;
insert into registration (c_id, s_id) values
('c101', 's101'),
('c102', 's101'),
('c103', 's101'),
('c104', 's101'),

('c101', 's102'),
('c102', 's102'),
('c104', 's102'),
('c105', 's102'),

('c102', 's103'),
('c103', 's103'),
('c104', 's103'),
('c105', 's103');

drop database enrollmentdb;
drop table enrollments;