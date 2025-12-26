package Day1;
import java.util.Scanner;
import java.util.*;

public class SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> nums = new ArrayList<>();
		Scanner sc= new Scanner (System.in);
		System.out.println("Enter the Size of the array ");
		int n=sc.nextInt();	
		System.out.println("Enter"+n+" Elements in array");
		for(int i=0;i<n;i++) {
			nums.add(sc.nextInt());
		}
		//Finding the smallest number in array
		int temp=Integer.MAX_VALUE;
		for(int i=0;i<n;i++) {
			if(nums.get(i)<temp) {
				temp=nums.get(i);
			}
		}
		System.out.println("The Smallest Number in the Array is "+ temp);
	}
	//Used a basic O(n) approach to find and store the smallest number

}
