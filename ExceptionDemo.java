package exceptionpack1;

import java.util.Scanner;

public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a, b, c;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1 : ");
		a = sc.nextInt();
		System.out.println("Enter num2 : ");
		b = sc.nextInt();
		c = a / b;
		System.out.println("Div = " + c);

		System.out.println("Program Terminating.......");
		sc.close();

	}

}
