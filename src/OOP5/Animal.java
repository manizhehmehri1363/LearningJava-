package OOP5;
//===========================================
//Java OOP Example - Polymorphism & final
//آموزش جاوا: چندریختی و کلیدواژه final
//نویسنده: Manizheh Mehri
//===========================================

public class Animal {
	//Attributes
	int age;
	double weight;
	String sound;
	boolean canFly;
	//final  double Avg=3.45;
	
	//Construktor
	public Animal(String sound, double weight, int age, boolean canFly){
		this.sound = sound;
		this.weight = weight;
		this.age = age;
		this.canFly = canFly;
	}
	//Construktor Default
	public Animal() {
		System.out.println("Animal object create( default constructor).");
	}
	//Method
	public void makeSound() {
	System.out.println(sound);	
	}
	
	public void grow() {
		weight++;
		System.out.println("The animal is growing.New weight: " + weight);
	}
	
	public void reproduce() {
		System.out.println("The animal is reproducing ...");
	}
	
	public void fly() {
		if(canFly) {
			System.out.println("This animal can fly!");
		}else {
			System.out.println("This animal cannot fly");
		
		}
	}

}
