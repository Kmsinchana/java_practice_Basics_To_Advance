
public class InheritanceMain3 {
public static void main(String[] args) {	
	Animal a ;   // line 1
	Dog d = new Dog();  // line 2 
	a = d;   // line 3
	 a.walk();   // works , because walk() is inherited  // line 4
	 a.sound(); // line 5 works, because sound() is overridden.  sound() version of Dog class is executed
	 //a.bite(); // line 6 fails, doesn't work, because this is exclusive to the Dog class
	Cat c = new Cat(); // line 7
	a = c;  // line 8 
	 a.walk();   // line 9 works , because walk() is inherited
	 a.sound(); //line 10 works, because sound() is overridden.  sound() version of Cat class is executed
	 
	 AnimalService.display(d);
	 AnimalService.display(c);
}
}
