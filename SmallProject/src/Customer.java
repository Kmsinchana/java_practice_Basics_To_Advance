
public class Customer {
	private String customerName;
	private int customerNumber;
	private Address address;
	public Customer(String customerName, int customerNumber, Address address) {
		super();
		this.customerName = customerName;
		this.customerNumber = customerNumber;
		this.address = address;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getCustomerNumber() {
		return customerNumber;
	}
	public void setCustomerNumber(int customerNumber) {
		this.customerNumber = customerNumber;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
}
