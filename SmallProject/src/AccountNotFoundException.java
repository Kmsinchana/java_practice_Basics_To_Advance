
public class AccountNotFoundException extends Exception {
   //checked exception
	int accountNumber;
	AccountNotFoundException(){	
	}
	public AccountNotFoundException(int accountNumber) {
		super();
		this.accountNumber = accountNumber;
	}
	@Override
	public String toString() {
		return "Account Not valid [accountNumber=" + accountNumber + "]";
	}
}
