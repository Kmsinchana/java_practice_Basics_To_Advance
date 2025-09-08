
public class GreetIntmMain1 {
public static void main(String[] args) {
//	Greet g = new BirthdayGreet();
//	g.wish("sinch");
//    g = new NewYearGreet();
//	g.wish("abc");
//	g = new ChristmasGreet();
//	g.wish("abc");
// example for abstraction 
	GreetService gs = new GreetService();
	gs.wish("sinch");
}
}
