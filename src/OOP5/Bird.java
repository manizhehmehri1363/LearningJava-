package OOP5;

public class Bird extends Animal{
	String color;
	
	public Bird(String sound, double weight, int age, String color) {
		super(sound, weight, age, true); //Calls parent constructor
		this.color = color;
	}
	public Bird() {
        super();
        System.out.println("Bird object created (default constructor).");
    }
	
	@Override
	public void makeSound() {
		super.makeSound(); //calls parent version first
		System.out.println("Bird says: " + sound);	
		}
	
    public void showInfo() {
    	System.out.println("Parent sound: " + super.sound);
    	System.out.println("child color: " + this.color);
    }
	
	//Method soecific to Bird
	public void buildNest() {
		System.out.println("the" + this.color +  "bird is building a nest.");
	}
}
