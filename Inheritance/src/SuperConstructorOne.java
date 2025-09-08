
public class SuperConstructorOne {
	String msg1;
	public SuperConstructorOne() {
		//super();
		System.out.println("one constructor");
	}
	public SuperConstructorOne(String msg1) {
		this.msg1 = msg1;
		System.out.println("msg1" +msg1);
	}
}
