package com.onetomanyuni;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
	@Id
private int depId;
private String depName;
@OneToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)// if it is eager is used then one select query along with join statement is used
@JoinColumn(name = "depid")//name of the foreign key related to child,it is not compulsory to mention this one extra table will be created which is called join/link table which effect the performance 
private List<Employee> empList = new ArrayList<>();
public Department() {
	super();
	// TODO Auto-generated constructor stub
}
@Override
public int hashCode() {
	return Objects.hash(depId, depName, empList);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Department other = (Department) obj;
	return depId == other.depId && Objects.equals(depName, other.depName) && Objects.equals(empList, other.empList);
}
public int getDepId() {
	return depId;
}
public void setDepId(int depId) {
	this.depId = depId;
}
public String getDepName() {
	return depName;
}
public void setDepName(String depName) {
	this.depName = depName;
}
public List<Employee> getEmpList() {
	return empList;
}
public void setEmpList(List<Employee> empList) {
	this.empList = empList;
}
public Department(int depId, String depName, List<Employee> empList) {
	super();
	this.depId = depId;
	this.depName = depName;
	this.empList = empList;
}

}
