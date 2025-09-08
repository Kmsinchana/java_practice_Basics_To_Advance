
public class NetSalaryCalculatorMain {
public static void main(String[] args) {
	NetSalaryCalculator n1 = new NetSalaryCalculator();
	n1.actSalary = 10023;
	n1.deduction = 212;
	n1.Calculation();
	n1 = null;
	n1.Calculation();
}
}
