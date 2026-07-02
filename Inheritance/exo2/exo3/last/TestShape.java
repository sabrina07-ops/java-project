package pwn3.Encapsulation.Inheritance.exo2.exo3.last;

public class TestShape {

	public static void main(String[] args) {
		Rectangle rec=new Rectangle(5,9);
		Circle cic=new Circle(4);
		System.out.println("the area for the rectangle is : "+rec.area());
		System.out.println("the primeter for the rectangle is : "+rec.primeter());
		System.out.println("the area for the Circle is : "+cic.area());
		System.out.println("the primeter for the rectangle is : "+cic.primeter());
	}

}
