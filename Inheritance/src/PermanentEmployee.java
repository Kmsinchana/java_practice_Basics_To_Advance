
public class PermanentEmployee extends Employee {
	private int monthlySalary;
	private double incomeTax;
	private double PF;
	private double insurence;
	public PermanentEmployee() {
		
	}
	public PermanentEmployee(int monthlySalary, double incomeTax, double pF, double insurence) {
		super();
		this.monthlySalary = monthlySalary;
		this.incomeTax = incomeTax;
		PF = pF;
		this.insurence = insurence;
	}
	public int getMonthlySalary() {
		return monthlySalary;
	}
	public void setMonthlySalary(int monthlySalary) {
		this.monthlySalary = monthlySalary;
	}
	public double getIncomeTax() {
		return incomeTax;
	}
	public void setIncomeTax(double incomeTax) {
		this.incomeTax = incomeTax;
	}
	public double getPF() {
		return PF;
	}
	public void setPF(double pF) {
		PF = pF;
	}
	public double getInsurence() {
		return insurence;
	}
	public void setInsurence(double insurence) {
		this.insurence = insurence;
	}
	public void CalculateNetSalary() {
		double perDaySalary = monthlySalary/30;
		double grossSalary = perDaySalary * getAttendence();
		double deduction = insurence + PF + insurence;
		double netsalary = grossSalary - deduction;
		System.out.println(grossSalary);
		System.out.println(deduction);
		System.out.println(netsalary);
	}
}
