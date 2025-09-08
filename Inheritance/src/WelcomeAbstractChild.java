
public class WelcomeAbstractChild extends WelcomeAbstract {
	public void getCall(String msg) {
	System.out.println(msg);
		
	}
	public static void main(String[] args) {
		WelcomeAbstractChild c = new WelcomeAbstractChild();
		c.getCall("everyone");
		c.showFullName("sinchana","KM");
	}
}
