package Day1;

import java.util.Scanner;

public class PrimeNotPrime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a number to see whether its Prime Or not Prime");
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
	    for(int i=2;i<n;i++) {
	    	if(n%i==0) {
	    		System.out.println("The Numbe is Not Prime");
	    		return;
	    	}
	    }
	    System.out.println("The Number is Prime");
	    
	}
	//Basic function of prime not prime iterate till less than that number starting from 2 if
	//number gets divided its not prime else its prime 

}
