package com.onetomanybi.copy;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BiOneToManyDepartmentEmployee {
public static void main(String[] args) {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("test1");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	DepartmentDup d1 = new DepartmentDup();
	d1.setDepId(1);
	d1.setDepName("sales");
	EmployeeDup e1 = new EmployeeDup(101,"Scott");
	EmployeeDup e2 = new EmployeeDup(102,"Allen");
	EmployeeDup e3 = new EmployeeDup(103,"smith");
	d1.getEmpList().add(e1);
	d1.getEmpList().add(e2);
	d1.getEmpList().add(e3);
	//this is compulsory in bidirectional
	e1.setDepartmentDup(d1);
	e2.setDepartmentDup(d1);
	e3.setDepartmentDup(d1);
	et.begin();
	em.persist(d1);
	et.commit();
	System.out.println("record added sucessfully");
}
}
//output now no update command only insert all the column
/*Hibernate: 
    create table DepartmentDup (
        depId integer not null,
        depName varchar(255),
        primary key (depId)
    ) engine=InnoDB
Hibernate: 
    create table EmployeeDup (
        empid integer not null,
        empName varchar(255),
        departmentDup_depId integer,
        primary key (empid)
    ) engine=InnoDB
Hibernate: 
    alter table EmployeeDup 
       add constraint FK7jjrt2rv8s86oesyjeijilbu7 
       foreign key (departmentDup_depId) 
       references DepartmentDup (depId)
Hibernate: 
    insert 
    into
        DepartmentDup
        (depName, depId) 
    values
        (?, ?)
Hibernate: 
    insert 
    into
        EmployeeDup
        (departmentDup_depId, empName, empid) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        EmployeeDup
        (departmentDup_depId, empName, empid) 
    values
        (?, ?, ?)
Hibernate: 
    insert 
    into
        EmployeeDup
        (departmentDup_depId, empName, empid) 
    values
        (?, ?, ?)
record added sucessfully
*/