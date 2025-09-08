
public class SuperChild extends SuperParent {
	int x=20;
	void m1() {
		System.out.println("inside the m1() of child class");
	}
	void m2() {
		System.out.println("inside the m2() of child class");
		System.out.println("value of x declare in parent class:"+ super.x);
		System.out.println("value of x declared in child class:"+x);
		System.out.println("now calling the m1() method declare in super class");
		super.m1();
		System.out.println("now calling the m1() method declare in subclass class");
		super.m1();
	}
}
