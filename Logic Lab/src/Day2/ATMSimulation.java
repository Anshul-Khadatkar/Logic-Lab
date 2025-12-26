package Day2;

import java.util.Scanner;

public class ATMSimulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Choose One of the options below");
		System.out.println("1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
		Scanner sc = new Scanner(System.in);
		boolean check = true;
		double balance = 1000.00;
		while (check) {
			int num = sc.nextInt();
			switch (num) {
			case 1: {
				System.out.println("Your balance is " + balance);
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
				break;
			}
			case 2: {
				System.out.println("Enter the Amount you want to deposit");
				balance += sc.nextDouble();
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
				break;
			}
			case 3: {
				System.out.println("Enter the Amount you want to Withdraw");
				Double val=sc.nextDouble();
				if(val<=balance) {
					balance-=val;
				}else {
					System.out.println("The value Exceeds your current balance use another no");
					break;
				}
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
				break;
			}
			case 4: {
				System.out.println("Program Exited Thanks for using our services");
				check = false;
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + num);
			}
		}

	}

}
