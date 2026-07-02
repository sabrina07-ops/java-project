package pwn3.Encapsulation.Inheritance.exo2;

public class TestStudent {

	public static void main(String[] args) {
		Student std=new Student("leon",28,18);
		System.out.println("the information of this student is : " +std.toString());
		System.out.println("cheking if the studetn is pased : " +std.isPassed());

	}

}
