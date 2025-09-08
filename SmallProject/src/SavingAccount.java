
public class SavingAccount extends BankAccount{
	private int intrestRate;


	public SavingAccount(int actNumber, double actBalance, Customer customer, int intrestRate) {
		super(actNumber, actBalance, customer);
		this.intrestRate = intrestRate;
	}

	public int getIntrestRate() {
		return intrestRate;
	}

	public void setIntrestRate(int intrestRate) {
		this.intrestRate = intrestRate;
	}
}
