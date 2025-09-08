
public class ArrayExample2 {
public static void main(String[] args) {
  ArrayExample2.intArray();
  ArrayExample2.doubleArray();
  ArrayExample2.stringArray();
}

public static void intArray() {
	int scores[];
	scores = new int[5];
	scores[0]=2;
	scores[1]=4;
	scores[2]=6;
	scores[3]=8;
	scores[4]=10;
	for(int i=0;i<5;i++) {
		System.out.println(scores[i]);
	}
}
public static void doubleArray() {
	double scores[]= new double[5];
	scores[0]=2.98;
	scores[1]=4.83;
	scores[2]=6.88;
	scores[3]=8.43;
	scores[4]=10.66;
	for(int i=0;i<5;i++) {
		System.out.println(scores[i]);
	}
}
public static void stringArray() {
	String scores[]= {"java","C++","C","python","new"};
	for(int i=0;i<5;i++) {
		System.out.println(scores[i]);
	}
}
}
