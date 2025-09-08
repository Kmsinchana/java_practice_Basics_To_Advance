
public class ContractEmployee extends Employee {
	private int contractduration;
	private double monthlyPayRate;
	private double tdx;
	public ContractEmployee() {
	}
	public int getContractduration() {
		return contractduration;
	}
	public void setContractduration(int contractduration) {
		this.contractduration = contractduration;
	}
	public double getMonthlyPayRate() {
		return monthlyPayRate;
	}
	public void setMonthlyPayRate(double monthlyPayRate) {
		this.monthlyPayRate = monthlyPayRate;
	}
	public double getTdx() {
		return tdx;
	}
	public void setTdx(double tdx) {
		this.tdx = tdx;
	}
	public ContractEmployee(int contractduration, double monthlyPayRate, double tdx) {
		super();
		this.contractduration = contractduration;
		this.monthlyPayRate = monthlyPayRate;
		this.tdx = tdx;
	}
	public void CalculateNetSalary() {
		double perDaySalary = monthlyPayRate/30;
		double grossSalary = perDaySalary * getAttendence();
		double netSalary = grossSalary - tdx;
		System.out.println(grossSalary);
		System.out.println(netSalary);
	}
}
