
public class CalculatorMain2 {
public static void main(String[] args) {
	Calculator C2 = new Calculator();
	C2.x = 387;
	C2.y = 120;
	
	int res1 = C2.sum();
	C2.prod();
	
	System.out.println("sun of C2.x and c2.y is:" +res1);
}
}
