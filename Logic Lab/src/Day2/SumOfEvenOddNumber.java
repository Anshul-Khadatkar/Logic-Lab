package Day2;

import java.util.Scanner;

public class SumOfEvenOddNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter no of Numbers you want to input");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int EvenSum = 0;
		int OddSum = 0;
		for (int i = 0; i < n; i++) {
			int num = sc.nextInt();
			if (num % 2 == 0) {
				EvenSum += num;
			} else {
				OddSum += num;
			}
		}
		System.out.println("The Sum of Even Numbers is" + EvenSum);
		System.out.println("The Sum of Odd Numbers is" + OddSum);
	}

}
