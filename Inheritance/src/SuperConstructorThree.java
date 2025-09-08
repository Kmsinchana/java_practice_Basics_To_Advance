
public class SuperConstructorThree extends SuperConstructorTwo {
	String msg3;
	public SuperConstructorThree() {
		//super(); no need to define the super it will call automatically
		System.out.println("Three constructor");
	}
	public SuperConstructorThree(String msg1,String msg2,String msg3) {
		super(msg1,msg2);
		this.msg3 =msg3;
		System.out.println("msg3" +msg3);
	}
}
