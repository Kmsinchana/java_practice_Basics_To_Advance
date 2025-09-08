
public class NetSalaryCalculator {
// take input as actual salry and deduction same as discountprice class
	double actSalary;
	double deduction;
	
	public void Calculation() {
		double priceAfterDeduction = actSalary - (actSalary * (deduction/100));
		System.out.println("Actual Price :" +actSalary);
		System.out.println("duscount Price :" +deduction);
		System.out.println("priceAfterDicountExpected is :" +priceAfterDeduction);
	}
}
