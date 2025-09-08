
public class ArrayExample4 {
public static void main(String[] args) {
  ArrayExample4.BankAccountArray();
}

public static void BankAccountArray() {
//	BankAccount b1[] = new BankAccount[3];// first b1 will be created with object as value and it b1[0]... will be stored as null untill b1[0] = new created 
//	b1[0] = new BankAccount();
	BankAccount b1[] = new BankAccount[] {
		new BankAccount(),
		new BankAccount(),
		new BankAccount(),
	};
	b1[0].actNumber = 123;
	b1[0].actBalance = 1000;
	b1[0].customerName = "abc";
	
	
	
//	b1[1] = new BankAccount();
	b1[1].actNumber = 456;
	b1[1].actBalance = 2000;
	b1[1].customerName = "def";

	
	//b1[2] = new BankAccount();
	b1[2].actNumber = 789;
	b1[2].actBalance = 3000;
	b1[2].customerName = "ghi";
	
//	b1[0].deposit(2022);
//	b1[0].withDraw(1292);
//	
//	b1[1].deposit(22);
//	b1[1].withDraw(222);
//	
//	b1[2].deposit(20);
//	b1[2].withDraw(3292);
//code to write who has more balance
	BankAccount res = b1[0];
	
	for(int i=1; i<3;i++) {
		if(b1[i].actBalance > res.actBalance) {
//			res.actBalance = b1[i].actBalance;
//			res.actNumber = b1[i].actNumber;
//			res.customerName = b1[i].customerName;
			res = b1[i];
		}
	}
	System.out.print("name"+res.customerName+"\n");
	System.out.print("account number"+res.actNumber+"\n");
	System.out.print("account balance"+res.actBalance+"\n");
}
}
