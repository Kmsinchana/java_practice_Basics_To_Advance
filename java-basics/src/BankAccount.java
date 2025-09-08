
public class BankAccount {
	double actNumber;
	String customerName;
	double actBalance;
	public void withDraw(double howMuch) {
		if (actBalance >= howMuch) {
			System.out.println("name" +customerName);
			System.out.println("the account balance before withdraw is :" +actBalance);
			actBalance = actBalance - howMuch;
			System.out.println("the account balance after withdraw is :" +actBalance);
		}
		else {
			System.out.println("withdraw cannot possible it is more than the account balance" + actBalance);
		}
	}
	public void deposit(double howMuch) {
		System.out.println("name" +customerName);
		System.out.println("the account balance before deposit is :" +actBalance);
		actBalance += howMuch;
		System.out.println("the account balance after deposit is :" +actBalance);
	}
}
