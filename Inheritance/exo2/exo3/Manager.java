package pwn3.Encapsulation.Inheritance.exo2.exo3;

public class Manager  extends Employee{
	private double bonus;
	public Manager(String name,double salary,double bonus) {
		super(name, salary);
		this.bonus=bonus;
	}
	public double getTotalSalary() {
		return this.bonus+this.getSalary();
	}
	@Override
	public String toString() {
		return super.toString()+"and the bonus is : " + bonus+"and the total salary is :"+ getTotalSalary();
	}

}
