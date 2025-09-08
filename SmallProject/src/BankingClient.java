
public class BankingClient {
public static void main(String[] args) {
	Address address = new Address("ckm",577102);
	Customer customer = new Customer("sinchana", 253635, address);
	BankAccount b = new SavingAccount(1234, 5000, customer, 5);
	BankAccount c = new SavingAccount(2345, 5000, customer, 5);
	IBankingOperations bank = new BankingOperationsImpl();
	//deposit
	try {
	bank.deposit(b, 200);
	}catch (Exception e) {
		System.out.println("exception occured "+e);
	}
	//withdraw without exception
	try {
		bank.withDraw(b, 2000);
		}catch (Exception e) {
			System.out.println("exception occured "+e);
	}
	//withdraw with exception
	try {
		bank.withDraw(b, 6000);
		}catch (Exception e) {
			System.out.println("exception occured "+e);
	}
	try {
		bank.showBalance(b);
		}catch (Exception e) {
			System.out.println("exception occured "+e);
	}
	
	try {
		bank.transferFunds(b,c,400);
		}catch (Exception e) {
			System.out.println("exception occured "+e);
	}
	
	
}
}
