
public class NetBankingCheckout implements Checkout {
	double availableBalance=10000;
	@Override
	public void processPayment(double checkOutAmount) {
		if (checkOutAmount>availableBalance) {
			System.out.println("checkout amount is greater than availble balnce");
		}
		double remainingBalance = availableBalance - checkOutAmount;
		System.out.println("net banking checkout");
		System.out.println("available balance: " +availableBalance);
		System.out.println("checkout amount: " +checkOutAmount);
		System.out.println("remaining balance: " +remainingBalance);
	}
}
