
public class WrapperDemo {
public static void main(String[] args) {
	//Integer x = new Integer(20);//depricated not available after version 9
	Integer x = Integer.valueOf(20);
	int y=20;
	System.out.println(x);
	System.out.println(y);
	System.out.println(Character.isAlphabetic('a'));
}
}
