
public class CheckoutMain1 {
	public static void main(String[] args) {
		Checkout ch = new DebitCardCheckout();
		ch.processPayment(3000);
		
		ch = new CreditCardCheckout();
		ch.processPayment(20000);
		
		ch = new NetBankingCheckout();
		ch.processPayment(4000);
	}
}
