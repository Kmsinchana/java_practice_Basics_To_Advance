
abstract public class Employee {
	private int empNumber;
	private String ename;
	private int attendence;
	public Employee() {
	}
	//abstract class and method are used
	abstract public void CalculateNetSalary();
	public Employee(int empNumber, String ename, int attendence) {
		super();
		this.empNumber = empNumber;
		this.ename = ename;
		this.attendence = attendence;
	}

	public int getAttendence() {
		return attendence;
	}
	public void setAttendence(int attendence) {
		this.attendence = attendence;
	}
	public int getEmpNumber() {
		return empNumber;
	}
	public void setEmpNumber(int empNumber) {
		this.empNumber = empNumber;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	
	
	
}
