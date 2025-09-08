
public class BankingOperationsImpl implements IBankingOperations{

	@Override
	public void withDraw(BankAccount bankAccount, int withDrawAmount) throws AccountNotFoundException{
		if(bankAccount.getActNumber()!=1234) {
			throw new AccountNotFoundException(1234);
		}
		if(bankAccount.getActBalance()<withDrawAmount) {
			throw new InSufficientFundsException(withDrawAmount);
		}
		bankAccount.setActBalance(bankAccount.getActBalance()-withDrawAmount);
		System.out.println("name :" +bankAccount.getCustomer().getCustomerName());
		System.out.println("withdraw sucessfull"+ bankAccount.getActBalance());
	}

	@Override
	public void deposit(BankAccount bankAccount, int depositAmount) throws AccountNotFoundException {
		if(bankAccount.getActNumber()!=1234) {
			throw new AccountNotFoundException(1234);
		}
		bankAccount.setActBalance(bankAccount.getActBalance()+depositAmount);
		System.out.println("deposit sucessfull");
	}

	@Override
	public void showBalance(BankAccount bankAccount) throws AccountNotFoundException {
		if(bankAccount.getActNumber()!=1234) {
			throw new AccountNotFoundException(1234);
		}
		System.out.println("the balance is :" +bankAccount.getActBalance());
	}

	@Override
	public void transferFunds(BankAccount accountSource, BankAccount accountTarget, int transferAmount) throws AccountNotFoundException {
		if(accountSource.getActNumber()!=1234) {
			throw new AccountNotFoundException(1234);
		}
		if(accountTarget.getActNumber()!=2345) {
			throw new AccountNotFoundException(1234);
		}
		if(accountSource.getActBalance() < transferAmount) {
			throw new InSufficientFundsException(transferAmount);
		}
		accountSource.setActBalance(accountSource.getActBalance()-transferAmount);
		accountTarget.setActBalance(accountTarget.getActBalance()+transferAmount);
	}

}
