package OOP3;

public class Employee {

    // Private fields (sensitive data) 
	 private String name;
	 private String employeeId;
	 private double salary;
	 
	// Constructor: initialize a new Employee
	 public Employee(String name, String employeeId, double salary)
	 {
		this.name=name;
		this.employeeId=employeeId;
		this.salary=salary;
		
	 }
	 
	 public Employee() {
		 
	 }
	 
	 public Employee(String name) {
		 this.name=name;
		 
	 }
// Setter & Getter methods: access private fields
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if(salary>=0) {
			this.salary = salary;
		}else {
			System.out.println("Invalid salary");
			
		}
		
	}
	//Display public employee information
	public void printinfo() {
		System.out.println("Name: " + name +",ID: " + employeeId);
	}

}
