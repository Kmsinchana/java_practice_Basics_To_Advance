
public class ThisConstructor {
			 ThisConstructor(){
				 this(10);//it will call the parametarized constructor
				 System.out.println("default constructor");
			 }
			 ThisConstructor(int a){
				 System.out.println("parametarized constructor");
			 }
	public static void main(String[] args) {
		new ThisConstructor();
		 System.out.println("main constructor");
	}
}
