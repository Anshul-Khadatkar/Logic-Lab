package Day2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class SecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter number of Elements");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		ArrayList<Integer> nums = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			nums.add(sc.nextInt());
		}
		int num = Integer.MIN_VALUE;
		int ans = 0;
		for (int i = 0; i < nums.size(); i++) {
			if (nums.get(i) > num) {
				ans = num;
				num = nums.get(i);

			}
		}
		System.out.println("The Smallest Number is " + ans);
	}

}
