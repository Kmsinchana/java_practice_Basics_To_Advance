
public class SuperConstructorTwo extends SuperConstructorOne{
	String msg2;
	public SuperConstructorTwo() {
		//super();
		System.out.println("two constructor");
	}
	public SuperConstructorTwo(String msg1,String msg2){
		super(msg1);
		this.msg2 = msg2;
		System.out.println("msg2" +msg2);
	}
}
