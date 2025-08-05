package exception.a;

import java.util.InputMismatchException;
import java.util.Scanner;

class MyException extends Exception{
	public MyException(String msg) {
		super(msg);
	}
}

public class Exception1 {
	public static int input() throws InputMismatchException, MyException {
		Scanner sc = new Scanner(System.in);
		System.out.print("입력>");
		int num = sc.nextInt();
		if (num<0)throw new MyException("입력값은 0보다 커야합니다");
		return num;
	}
	public static void main(String[] args) {
		try {
			System.out.println(input());
		} catch (InputMismatchException e) {
			e.getStackTrace();
			System.out.println(e.getMessage());
		} catch (MyException e) {
			e.printStackTrace();
		}
		

	}
}
