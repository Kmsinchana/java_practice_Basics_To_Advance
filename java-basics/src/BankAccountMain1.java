
public class BankAccountMain1 {
public static void main(String[] args) {
	BankAccount b1 = new BankAccount();
	b1.actBalance = 6762726;
	b1.customerName = "sinchana";
	b1.actBalance =1000;
	
	b1.withDraw(500);
	b1.deposit(500);
	b1.withDraw(2000);
	
}
}
