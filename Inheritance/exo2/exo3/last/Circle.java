package pwn3.Encapsulation.Inheritance.exo2.exo3.last;

public class Circle extends Shape {
	private double radius;
	public Circle(double radius) {
		this.radius=radius;
	}
	@Override
	public double area() {
		return (radius*radius)*3.14;
	}
	@Override
	public double primeter() {
		return (2*3.14*radius);
	}

}
