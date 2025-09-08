
public class Employee {
	private int empNumber=12;
	private String ename;
	private int attendence;
	public Employee() {
	}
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
