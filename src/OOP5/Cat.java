package OOP5;

public class Cat extends Animal{
	String favoriteFood;
	
	public Cat(String sound,double weight, int age,String favoriteFood){
		super(sound, weight, age,false);
		this.favoriteFood = favoriteFood;
	}
	public Cat() {
	  super();
	  System.out.println("Cat object created (default constructor).");
	}
	
	@Override
	public void makeSound() {
		super.makeSound();
		System.out.println("Cat says; " + sound);	
		}
	
	public void scratch() {
		System.out.println("The cat is scratching!");
	}
    
	public void eat() {
		System.out.println("The cat loves eating " + this.favoriteFood + ".");
	}
	public void showInfo() {
		System.out.println("Parent sound: " + super.sound);
		System.out.println("child favorite food; " + this.favoriteFood);
	}
}
