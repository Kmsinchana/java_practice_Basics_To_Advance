package com.onetomanyuni;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class OneToManyDepartmentEmployee {
public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("test1");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	Department d1 = new Department();
	d1.setDepId(1);
	d1.setDepName("sales");
	Employee e1 = new Employee(101,"Scott");
	Employee e2 = new Employee(102,"Allen");
	Employee e3 = new Employee(103,"smith");
	d1.getEmpList().add(e1);
	d1.getEmpList().add(e2);
	d1.getEmpList().add(e3);
	et.begin();
	em.persist(d1);
	et.commit();
	System.out.println("record added sucessfully");
}
}
//here while adding a fk it will run update command for each solution:bidirectional
/*Hibernate: 
    create table Department (
        depId integer not null,
        depName varchar(255),
        primary key (depId)
    ) engine=InnoDB
Hibernate: 
    create table Employee (
        empid integer not null,
        empName varchar(255),
        depid integer,
        primary key (empid)
    ) engine=InnoDB
Hibernate: 
    alter table Employee 
       add constraint FKl21kmltdswtwc20m9mswk0277 
       foreign key (depid) 
       references Department (depId)
Hibernate: 
    insert 
    into
        Department
        (depName, depId) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        Employee
        (empName, empid) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        Employee
        (empName, empid) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        Employee
        (empName, empid) 
    values
        (?, ?)
Hibernate: 
    update
        Employee 
    set
        depid=? 
    where
        empid=?
Hibernate: 
    update
        Employee 
    set
        depid=? 
    where
        empid=?
Hibernate: 
    update
        Employee 
    set
        depid=? 
    where
        empid=?
record added sucessfully*/