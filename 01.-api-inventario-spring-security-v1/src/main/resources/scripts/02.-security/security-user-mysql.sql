create database curs_000228_ss63;

use curs_000228_ss63;

CREATE TABLE seg_user (
  user_id int NOT NULL auto_increment,
  user varchar(60) NOT NULL UNIQUE,
  password varchar(60) NOT NULL,
  name varchar(255) NOT NULL UNIQUE,
  state char(1) default '1',
  PRIMARY KEY (user_id)
);

insert into seg_user(user,password,name) values('anovoa','$2a$12$OMzvjjursGW6wBVgZkXdLOVpsTMaZHA4OLgAcSyuhNsXNSB.N.n4.','Aristedes Novoa');
insert into seg_user(user,password,name) values('jperez','$2a$12$/2p94aEw34.v5umXdxG4U.lmWYqK0PmCX4qn2ESgIYaxPKwCdUcne','Juan Perez');
insert into seg_user(user,password,name) values('mrojas','$2a$12$1aMOfkMIC.V4JY4lThB8ieQhlSH6bj7K60Tk7xgzWQ4Td4h/l9AiW','Martha Rojas');

select * from seg_user;

------------------------------------------------------------------------------------------------------------------------------------------


CREATE TABLE seg_authority (
  authority_id int NOT NULL,
  name varchar(255) DEFAULT NULL,
  PRIMARY KEY (authority_id)
);

CREATE TABLE seg_user_authority (
  user_id int NOT NULL,
  authority_id int NOT NULL,
  PRIMARY KEY (user_id,authority_id),
  CONSTRAINT fk_user_authority_authority FOREIGN KEY (authority_id) REFERENCES seg_authority (authority_id),
  CONSTRAINT fk_user_authority_user FOREIGN KEY (user_id) REFERENCES seg_user (user_id)
) ;

insert into seg_authority(authority_id,name) values(1,'role_admin');  
insert into seg_authority(authority_id,name) values(2,'role_user');
insert into seg_authority(authority_id,name) values(2,'role_super');  

select * from seg_authority;

insert into seg_user_authority(user_id,authority_id) values(1,1);  
insert into seg_user_authority(user_id,authority_id) values(1,2); 
 
insert into seg_user_authority(user_id,authority_id) values(2,2); 

select * from seg_user_authority;