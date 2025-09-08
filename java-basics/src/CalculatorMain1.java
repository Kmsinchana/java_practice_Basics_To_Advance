
public class CalculatorMain1 {
public static void main(String[] args) {
	Calculator C1;// this is declaration, space is not allocated to object
	C1 = new Calculator();//space is allocated in memory include variable and methods
	C1.x = 10;
	C1.y = 20;
	int res = C1.sum();
	C1.prod();
	System.out.println("the sun of c1.x and c1.y is=" +res);
}
}
