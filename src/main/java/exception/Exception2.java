package exception;

public class Exception2 {
	public static void check() throws ArithmeticException{
		System.out.println("내부 메서드");
		int div =5/0;
	}
	public static void main(String[] args) {
		try {
			check();
		} catch (ArithmeticException e) {
			System.out.println("0으로 나눌 수 없습니다");
		}
	}
}
