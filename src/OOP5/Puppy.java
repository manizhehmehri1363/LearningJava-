package OOP5;

public class Puppy extends Dog {
	String favoriteToy;
	
	Puppy(String sound, double weight, int age,String breed ,String favoriteToy){
		super(sound, weight, age, breed);
		this.favoriteToy = favoriteToy;
	}
	@Override
	public void makeSound() {
		System.out.println("Puppy makes a cute bark: " + sound);
	}
	
//	@Override
//    void wagTail() {  // ❌ ERROR — Final
//		System.out.println("The Dog is waggin its taill!");
//	}

	public void play() {
		System.out.println("Puppy is playing with its favorite toy : " + favoriteToy);
	}
}
