
public class ArrayExample3 {
public static void main(String[] args) {
  ArrayExample3.intArray();
}

public static void intArray() {
	int scores[][];
	scores = new int[3][3];
	for(int i=0;i<3;i++) {
		for(int j=0;j<3;j++)
		System.out.println(scores[i][j]);
	}
}
}
