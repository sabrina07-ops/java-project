package pwn3.Encapsulation.Inheritance.exo2;

public class Person {
	private String name;
	private int age;
	public Person(String name,int age) {
		this.name=name;
		this.age=age;
	}
	public String getName() {
		return this.name;
	}
	public int getAge() {
		return this.age;
	}
	public void setName(String name) {
		this.name=name;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public String toString() {
		return "the name of the person is : " + name + "and the age of this person is : " + age ;
	}

}
