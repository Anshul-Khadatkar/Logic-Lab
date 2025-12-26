package Day2;

import java.util.Scanner;

public class factorialUsingRecursion {

	static int recursion(int n) {
        if (n == 0 || n == 1) {
            return 1;   // base case
        }
        return n * recursion(n - 1);
    }

    public static void main(String[] args) {

        System.out.println("Enter a number you want factorial of");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int ans = recursion(n);
        System.out.println("The Answer is " + ans);
    }

}
//Below is incomplete code with syntax issues
//public class factorial {
//	public static int recursion(int num,int val) {
//		if(val==0) {
//			return num;
//		}
//		num*=val;
//		
//	}
//}
//public static void main(String[] args) {
//	// TODO Auto-generated method stub
//	System.out.println("Enter a Number you want factorial of");
//	Scanner sc= new Scanner(System.in);
//	int n= sc.nextInt();
//	int val=n;
//	int ans= recursion(n,val);
//	System.out.println("The Answer is "+ ans);
//	
//}