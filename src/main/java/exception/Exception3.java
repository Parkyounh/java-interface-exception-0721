package exception;

public class Exception3 {
	public static void method() throws ClassNotFoundException{
		Class.forName("asdsadasdasda");
	}
	public static void main(String[] args) throws ClassNotFoundException {
		method();
	}
}
