package Day2;

import java.util.Scanner;

public class Temprature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a Temprature");
		Scanner sc= new Scanner(System.in);
		int temp=sc.nextInt();
		System.out.println("Type F to convert to farhenheit C for Celcius");
		char val=sc.next().charAt(0); //Uses string and returns the first Index
		String ans="";
		int result = 0;
		switch (val) {
		case 'C': 
			 result = (temp - 32) * 5 / 9;
			 ans="Celcius";
			break;
		case 'F':
			 ans="Farenheit";
			 result = (temp * 9 / 5) + 32;
			break;
		 default:
             System.out.println("Invalid choice");
             return;
		
		}
		System.out.println("The  temprature in "+ans+" is " + result);
	}

}
