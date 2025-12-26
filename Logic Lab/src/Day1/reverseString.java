package Day1;

import java.util.Scanner;

public class reverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a String you want to reverse");
		Scanner sc = new Scanner(System.in);

		String str = sc.next();
		StringBuilder sb = new StringBuilder(str);

		int j = str.length() - 1;

		for (int i = 0; i < str.length() / 2; i++) {
			char temp = sb.charAt(i);
			sb.setCharAt(i, sb.charAt(j));
			sb.setCharAt(j, temp);
			j--;
		}

		System.out.println("The reversed String is " + sb);
	}
	// Used a Basic Two pointer Approach but like c++ there was no swap function
	// hence use temporary variable
	// and string builders to accomplish that.

}
