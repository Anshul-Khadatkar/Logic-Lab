package Day2;

import java.util.Scanner;

public class PalindromeChecker {
	public static void main (String [] args) {
		System.out.println("Enter a String");
		Scanner sc= new Scanner(System.in);
		String str=sc.next();
		int i=0;
		int j=str.length()-1;
		while(i<j) {
			if(str.charAt(i)!=str.charAt(j)) {
				System.out.println("The string is not a palindrome");
				return;
			}
			i++;
			j--;
		}
		System.out.println("The string is a Palindrome");
		
		
	}
}
//Using a for loop 
//package Day2;
//
//import java.util.Scanner;
//
//public class PalindromeChecker {
//	public static void main(String[] args) {
//		System.out.println("Enter a String");
//		Scanner sc = new Scanner(System.in);
//		String str = sc.next();
//
//		int n = str.length();
//
//		for (int i = 0; i < n / 2; i++) {
//			if (str.charAt(i) != str.charAt(n - 1 - i)) {
//				System.out.println("The string is not a Palindrome");
//				return;
//			}
//		}
//
//		System.out.println("The string is a Palindrome");
//	}
//}

