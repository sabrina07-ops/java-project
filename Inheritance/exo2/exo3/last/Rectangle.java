package pwn3.Encapsulation.Inheritance.exo2.exo3.last;

public class Rectangle extends Shape {
	private double length;
	private double width;
	public Rectangle(double length,double width) {
		this.length=length;
		this.width=width;
	}
	@Override
	public double area() {
		return length*width;
	}
	@Override
	public double primeter() {
		return (length+width)*2;
	}
	
	

}
