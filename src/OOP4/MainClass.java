package OOP4;

public class MainClass {

	public static void main(String[] args) {
		//Create employees
		Employee emp1 = new Employee("Ali",5000);
		Employee emp2 = new Employee("Sara", 6000);
		// Access static field using class
		System.out.println("Default annual bonus:" + Employee.getAnnualBonus());
		
		//Update the annual bonus using static method
		Employee.setAnnualBonus(1500);
		System.out.println("\nAfter bonus update: ");
		
		//Display total salary for each employee
		System.out.println(emp1.getName()+ " total sallary: " + emp1.getTotalSalary());
		System.out.println(emp2.getName()+ " total sallary: " + emp2.getTotalSalary());
	}
}