package com.onetomanybi.copy;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class EmployeeDup {
	@Id
private int empid;
private String empName;
@ManyToOne
private DepartmentDup departmentDup;
public EmployeeDup() {
	super();
	// TODO Auto-generated constructor stub
}
public EmployeeDup(int empid, String empName) {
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
	EmployeeDup other = (EmployeeDup) obj;
	return Objects.equals(empName, other.empName) && empid == other.empid;
}
public DepartmentDup getDepartmentDup() {
	return departmentDup;
}
public void setDepartmentDup(DepartmentDup departmentDup) {
	this.departmentDup = departmentDup;
}
}
