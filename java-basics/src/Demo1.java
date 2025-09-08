
public class Demo1 {
	int a;
	int b;
		Demo1(){
			 a = 0;
		}
		Demo1(int a){
			this.a = a;
		}
		Demo1(int a, int b){
			this.a = a;
			this.b = b;
		}
		void print() {
			System.out.println("value a is:" +a);
			System.out.println("value b is:" +b);
		}
		public static void main(String[] args) {
			Demo1 d= new Demo1();
			Demo1 d1 = new Demo1(8);
			Demo1 d2 = new Demo1(9,10);
			d.print();
			d1.print();
			d2.print();
		}
}
