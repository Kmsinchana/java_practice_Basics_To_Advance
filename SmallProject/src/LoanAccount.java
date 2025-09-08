
public class LoanAccount extends BankAccount{
	private int actualLoanAmount;
	private int PaidLoanAmount;
	
	public LoanAccount(int actNumber, double actBalance, Customer customer, int actualLoanAmount, int paidLoanAmount) {
		super(actNumber, actBalance, customer);
		this.actualLoanAmount = actualLoanAmount;
		PaidLoanAmount = paidLoanAmount;
	}
	public int getActualLoanAmount() {
		return actualLoanAmount;
	}
	public void setActualLoanAmount(int actualLoanAmount) {
		this.actualLoanAmount = actualLoanAmount;
	}
	public int getPaidLoanAmount() {
		return PaidLoanAmount;
	}
	public void setPaidLoanAmount(int paidLoanAmount) {
		PaidLoanAmount = paidLoanAmount;
	}
	
}
