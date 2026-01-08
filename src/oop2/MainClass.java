package oop2;

public class MainClass {

	public static void main(String[] args) {
		Person person1= new Person();
	    person1.setName("Ali");
	    person1.setFamily("Rahmani");
	    person1.setAge(25);
	    
	    System.out.println(person1.getName());
	    System.out.println(person1.getFamily());
	    System.out.println(person1.getAge());
	    
	    Person person2 =new Person();
	    person2.setName("Mehdi");
	    person2.setFamily("Abedi");
	    person2.setAge(30);
	    
	    System.out.println(person2.getName());
	    System.out.println(person2.getFamily());
	    System.out.println(person2.getAge());
	    
	}

}
