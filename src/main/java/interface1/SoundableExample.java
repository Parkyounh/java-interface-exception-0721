package interface1;

public class SoundableExample{
	public static void main(String[] args) {
		printSound(new Cat());
		printSound(new Dog());
	}
	
	public static void printSound(Soundable soundable) { //매개변수 다형성 
		System.out.println(soundable.sound());
	}
	
}