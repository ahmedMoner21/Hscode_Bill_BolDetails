--create companies table
create table COMPANIES(

	id int(11) unsigned auto_increment not null  ,
    tax_number varchar(50) not null,
    comp_name varchar(50) not null,
    time_stamp timestamp DEFAULT CURRENT_TIMESTAMP ,
    changer_id int(11),
    constraint pk_100 primary key (id)


);

alter table COMPANIES
add constraint pk_100 primary key (id);

--insert in companies table
insert into companies(`tax_number`, `comp_name`,`changer_id`)
values("534-987-323", "comp1", 1), ("534-987-345", "comp2", 1),("534-677-323", "comp3", 2);

--make tax number unique
alter table companies
add constraint unique_100 unique (tax_number);


--create bill of lading table
create table bill_of_lading(


	id int(11) unsigned auto_increment not null,
    nbr varchar(50) not null,
    agent_id int(11) unsigned not null,
    time_stamp timestamp default current_timestamp,
    changer_id int(11) unsigned not null,
    constraint pk_101 primary key (id),
    constraint fk_101_100 foreign key (agent_id) references companies (id)

);



create table bol_details(

	id int(11) unsigned auto_increment not null,
    serial_number varchar(30) not null unique,
    hscode_id int(11) unsigned not null,
    bill_id int(11) unsigned not null,
    weight float(8,4) not null,
    volume float(8,4) not null,
    count int not null,
    time_stamp timestamp default current_timestamp,
    changer_id int(11) unsigned not null,
    constraint pk_102 primary key(id),
    constraint fk_102_101 foreign key(bill_id) references bill_of_lading(id),
    constraint fk_102_99 foreign key(hscode_id) references hscode(id)



);




--on delete cascade in bill of lading and company
ALTER TABLE bill_of_lading
ADD CONSTRAINT fk_101_100
FOREIGN KEY (agent_id) REFERENCES companies(id)
ON DELETE CASCADE;

--on delete cascade in bol items and hscode
ALTER TABLE bol_details
ADD CONSTRAINT fk_102_101
FOREIGN KEY (bill_id) REFERENCES bill_of_lading(id)
ON DELETE CASCADE;


--on delete cascade in bol items and bill_id
ALTER TABLE bol_details
ADD CONSTRAINT fk_102_101
FOREIGN KEY (bill_id) REFERENCES bill_of_lading(id)
ON DELETE CASCADE;