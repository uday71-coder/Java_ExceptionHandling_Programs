package exceptionpack1;

import java.util.Scanner;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 0, b = 0, c = 0;
		String s;
		Scanner sc = new Scanner(System.in);

		try {
			System.out.println("Enter Num1 : ");
			s = sc.nextLine();
			a = Integer.parseInt(s);

			System.out.println("Enter Num2 : ");
			s = sc.nextLine();
			b = Integer.parseInt(s);

			c = a / b;

			System.out.println("Div = " + c);
		} catch (NumberFormatException e1) {
			System.out.println("Error1 : " + e1);
		} catch (ArithmeticException e2) {
			System.out.println("Error1 : " + e2);
		}
		System.out.println("Program Terminating......");
		sc.close();

	}

}
