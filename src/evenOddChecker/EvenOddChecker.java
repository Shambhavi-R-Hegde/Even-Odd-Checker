package evenOddChecker;

import java.util.Scanner;

public class EvenOddChecker {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		boolean ch=true;
		
		while(true) {
			System.out.println("Please enter a number to check if the number is even or add :");
			int number=sc.nextInt();
			
			if(number%2==0 || number==0) {
				System.out.println("This is an even number");
			}else {
				System.out.println("This is an odd number");
			}
			
			while(ch) {
				
				System.out.println("Do you want to check another number? (y/n): ");
				String choice=sc.next();
				
				if(choice.equalsIgnoreCase("n")) {
					System.out.println("Thank you for using the Even Odd Checker(❁´◡`❁)!!");
					sc.close();
					ch=false;
				}else if(choice.equalsIgnoreCase("y")) {
					break;
				}else {
					System.out.println("Invalid Input. Please enter y or n");
				}
			}
		}

	}

}
