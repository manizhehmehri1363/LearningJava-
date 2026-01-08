package OOP5;

public class Main {

	public static void main(String[] args) {
		 
		//superclass(parent),subclass(child)
		System.out.println("=== Object Creation ===");
		Dog dog =new Dog("Woof Woof", 10.5, 3,"Golden Retriever");
		Cat cat =new Cat("Meow", 0.4 , 1, "Fish");
		Bird bird=new Bird("Tweet!", 0.2, 2, "blue");
		
		//Test Dog Clas
		System.out.println("\n===Test Dog Class===");
		dog.makeSound();
		dog.grow();
		dog.fly();
		dog.wagTail();
		dog.showInfo();
		
		//Test Cat Class
		System.out.println("\n===Test Cat Class===");
		cat.makeSound();
		cat.grow();
		cat.fly();
		cat.scratch();
		cat.showInfo();
		
		//Test Bird Class
		System.out.println("\n===Test Bird Class===");
		bird.makeSound();
		bird.grow();
	    bird.fly();	
		bird.buildNest();
		bird.showInfo();	
	// ===============================
   // بخش آموزش Polymorphism
  // ===============================
		System.out.println("\\n===Test Polymorphism ====");
		
		Animal a1 = new Bird ("Tweet!", 0.2, 2,"Blue");
		Animal a2 = new Cat("Meow",0.4, 1,"Fish");
		Animal a3 = new Dog("Woof Woof" , 10.5, 3,"Golden Retriever");
		
		a1.makeSound(); //Bird version
		a2.makeSound(); //Cat version
		a3.makeSound(); //Dog version
		
		System.out.println("\n=== Final Method Example ===");
		Dog d2 = new Dog("Bark!", 9.5, 5 ,"Husky");
		d2.wagTail();
		d2.makeSound();
		
		System.out.println("\n===Inheriting Dog class ===");
		Puppy p1 = new Puppy("Woof!", 3.2 , 1, "Labrador", "Rubber Bone");
		p1.makeSound();
		p1.wagTail();
		p1.play();
	}

}
