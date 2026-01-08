package OOP5;

public class Dog extends Animal  {
	
	String breed;

	//Constructor
	public Dog(String sound, double weight, int age,String breed) {
	    super(sound, weight, age, false);
	    this.breed = breed;  
	}
	public Dog() {
		super();
		System.out.println("Dog object created (default constructor).");
	}
	
	@Override
	public void makeSound() {
		super.makeSound();
		System.out.println("Dog says: " + sound);
	}
	//New method specific to Dog
	final void wagTail() {
		System.out.println("The Dog is waggin its taill!");
	}
	public void showInfo() {
		System.out.println("Parent sound : " + super.sound);
		System.out.println("Child breed : " + this.breed);
	}

}
