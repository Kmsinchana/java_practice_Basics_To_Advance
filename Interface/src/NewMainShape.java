
public class NewMainShape implements FinalShape{
public static void main(String[] args) {
	Shape s = new NewMainShape();
	s.shapeDisplay();
	//s.two();//invalid
	//all are valid
	FinalShape f = new NewMainShape();
	f.shapeDisplay();
	f.two();
	f.three();
}

@Override
public void shapeDisplay() {
	// TODO Auto-generated method stub
	
}

@Override
public void extendedShapeDisplay() {
	// TODO Auto-generated method stub
	
}

@Override
public void two() {
	// TODO Auto-generated method stub
	
}

@Override
public void three() {
	// TODO Auto-generated method stub
	
}
}
