package pwn3.Encapsulation.Inheritance.exo2;

public class Student extends Person {
	private double grade ;
	public Student(String name,int age,double grade) {
		super (name, age);
		this.grade=grade;
	}
	public boolean isPassed() {
		if(this.grade>10) {
			return true;
		}else {
			return false;
		}
	}
	@Override
	public String toString() {
		return super.toString()+" and the grade is : " +this.grade;
	}
	

}
