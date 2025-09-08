
public class Inheritance2 {
public static void main(String[] args) {
	PermanentEmployee p1 = new PermanentEmployee();
	p1.setEmpNumber(750);
	p1.setEname("acd");
	p1.setAttendence(21);
	p1.setMonthlySalary(1500);
	p1.setIncomeTax(3000);
	p1.setPF(100);
	p1.setInsurence(300);
	System.out.println("Permanent employee");
	System.out.println("Employee Number: " + p1.getEmpNumber());
	System.out.println("Employee Name: " + p1.getEname());
	System.out.println("Attendance: " + p1.getAttendence());
	System.out.println("Monthly Salary: " + p1.getMonthlySalary());
	System.out.println("Income Tax: " + p1.getIncomeTax());
	System.out.println("Provident Fund: " + p1.getPF());
	System.out.println("Insurance: " + p1.getInsurence());
	
	ContractEmployee c1 = new ContractEmployee();
	c1.setEmpNumber(7902);
	c1.setEname("sdf");
	c1.setAttendence(28);
	c1.setContractduration(3);
	c1.setTdx(1000);
	c1.setMonthlyPayRate(40000);
	System.out.println("Contract employee");
	System.out.println("Employee Number: " + c1.getEmpNumber());
	System.out.println("Employee Name: " + c1.getEname());
	System.out.println("Attendance: " + c1.getAttendence());
	System.out.println("Contract Duration: " + c1.getContractduration() + " years");
	System.out.println("Tax Deducted (Tdx): " + c1.getTdx());
	System.out.println("Monthly Pay Rate: " + c1.getMonthlyPayRate());

	
	EmployeeService.callSalary(p1);

	EmployeeService.callSalary(c1);
	
	
}
}
