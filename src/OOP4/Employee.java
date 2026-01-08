package OOP4;

public class Employee {
	private String name;
	private double salary;
	
	//Static field: shared among all employees
	private static double annualBonus = 1000;
	
	//Constructor
	public Employee(String name, double salary) {
		this.name = name;
		this.salary= salary;
	}
	// Getter for regular fields

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	// Static method: access or modify the shared field
	public static void setAnnualBonus(double bonus) {
		if (bonus >= 0) {
			annualBonus = bonus;
			
		}
	}
	public static double getAnnualBonus() {
		return annualBonus;
	}
  // Method to calculate total salary including bonus
	public double getTotalSalary() {
		return salary + annualBonus;
	}
}
