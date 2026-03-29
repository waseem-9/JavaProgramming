package DeclarationAndAccessModifier;

abstract class Shape{
	abstract void draw(); //Abstract Method
}
class Circle extends Shape{

	@Override
	void draw() {
		// TODO Auto-generated method stub
         System.out.println("Drawing Circle");
	}
	
}
class Square extends Shape{

	@Override
	void draw() {
		// TODO Auto-generated method stub
		System.out.println("Drawing Square");
	}
	
}
public class AbstractMethodEx1 {
	public static void main(String[] args) {
		Shape s1=new Circle();
		Shape s2= new Square();
		s1.draw();
		s2.draw();
	}
}
