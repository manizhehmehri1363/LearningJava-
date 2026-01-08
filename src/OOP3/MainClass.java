package OOP3;

public class MainClass {

	public static void main(String[] args) {
		// Step 1: Create a new employee using the constructor
		Employee emp=new Employee("Ali", "E12345",5000);
		Employee emp1=new Employee();
		Employee emp2=new Employee("Reza");
		
		// Step 2: Display initial employee information
		System.out.println("Initial employee info:");
		emp.printinfo();
		
		//step 3 :Change employee name and salary using setters
		emp.setName("Ali Reza");
		emp.setSalary(8000);
		
		//step 4 :Display updated employee information
		System.out.println("Updated employee info:");
		emp.printinfo();
		
		//step 5 :Access sensitive data using getter (controlled)
		System.out.println("Employee salry:" + emp.getSalary());
	
	}

}
