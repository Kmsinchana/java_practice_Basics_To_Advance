package com.onetomanyuni;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	@Id
private int empid;
private String empName;
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}
public Employee(int empid, String empName) {
	super();
	this.empid = empid;
	this.empName = empName;
}
public int getEmpid() {
	return empid;
}
public void setEmpid(int empid) {
	this.empid = empid;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
@Override
public int hashCode() {
	return Objects.hash(empName, empid);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Employee other = (Employee) obj;
	return Objects.equals(empName, other.empName) && empid == other.empid;
}
}
