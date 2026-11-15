package mid;

import java.util.Scanner;

public class Driver {
	
	static int display() {
		
		System.out.println("Hello Nigga!");
		
		
		System.out.print("\nEnter a number: ");
		Scanner sc = new Scanner(System.in);
		
		int num = sc.nextInt();
		
		System.out.print("\nThe number you entered is "+num);
		
		sc.close();
		
		return num;
	}
	
	
	static int sum(int a, int b) {
		
		int sum = a + b;
		return sum;
	}

	public static void main(String[] args) {
		
		int result = display();
		System.out.print("\nThe number fetched from the method is ");
		System.out.print(result);
		
		System.out.print("\nThe sum of the two numbers is ");
		int result2 = sum(10, 20);
		System.out.print(result2);
		
	
	}

}
