
public class InSufficientFundsException extends RuntimeException{
	//unchecked exception
	int withdra;
	InSufficientFundsException(){
		
	}
	@Override
	public String toString() {
		return "funds not available [withdra=" + withdra + "]";
	}
	public InSufficientFundsException(int withdra) {
		super();
		this.withdra = withdra;
	}
	
}
