package Day3;

import java.util.Scanner;

public class ATMsimulatorWithChecks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Choose One of the options below");
		System.out.println("1. Check balance\n2. Deposit\n3. Withdraw \n4. Change PIN \n5. Exit");
		Scanner sc = new Scanner(System.in);
		double balance = 1000.00;
		int PIN=1234;
		
		while (true) {
			int num = sc.nextInt();
			switch (num) {
			case 1: {
				System.out.printf("Your balance is %.2f%n", balance); //See how format specifier works
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw \n4. Change PIN \n5. Exit");
				break;
			}
			case 2: {
				System.out.println("Enter the Amount you want to deposit");
				double val=sc.nextDouble();
				if(val>0){
					balance+=val;
				}else{
					System.out.println("Enter a Positive value to deposit");
				};
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw \n4. Change PIN \n5. Exit");
				break;
			}
			case 3: {
				System.out.println("Enter the Amount you want to Withdraw");
				double val = sc.nextDouble();
				System.out.println("Enter your PIN");
				int pin=sc.nextInt();
				if(pin==PIN) {
					if (val <= balance && val>0) {
						balance -= val;
					} else {
						System.out.println("The value Exceeds your current balance use another no and also use positive numbers");
						break;
					}
				}else {
					System.out.println("Wrong PIN try again ");
				}
				
				System.out.println("1. Check balance\n2. Deposit\n3. Withdraw \n4. Change PIN \n5. Exit");
				break;
			}
			case 4:{
				System.out.println("Enter current PIN");
				int pin = sc.nextInt();
				if(pin==PIN) {
					System.out.println("Enter new PIN");
					PIN=sc.nextInt();
				}else {
					System.out.println("Wrong PIN try again ");
				}
				break;
			}				
			default:
				System.out.println("Enter a proper choice ");
				continue;
			}
			if(num==5) {
				System.out.println("Program Exited Thanks for using our services");
				break;
			}
		}
	}

}

//package Day3;
//
//import java.util.Scanner;
//
//public class ATMsimulatorWithChecks {
//
//    // Global variables (shared across methods)
//    static double balance = 0.0;
//    static int pin = 1234;
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        while (true) {
//            // Menu
//            System.out.println("\n--- ATM MENU ---");
//            System.out.println("1) Deposit");
//            System.out.println("2) Withdraw");
//            System.out.println("3) Check Balance");
//            System.out.println("4) Change PIN");
//            System.out.println("5) Exit");
//            System.out.print("Enter option: ");
//
//            int choice = sc.nextInt();
//
//            switch (choice) {
//
//                case 1:
//                    deposit(sc);
//                    break;
//
//                case 2:
//                    withdraw(sc);
//                    break;
//
//                case 3:
//                    printBalance();
//                    break;
//
//                case 4:
//                    changePin(sc);
//                    break;
//
//                case 5:
//                    System.out.println("Thank you for using the ATM.");
//                    break; // exit loop
//
//                default:
//                    System.out.println("Invalid option. Try again.");
//                    continue; // re-show menu
//            }
//
//            if (choice == 5)
//                break;
//        }
//
//        sc.close();
//    }
//
//    // Deposit method
//    static void deposit(Scanner sc) {
//        System.out.print("Enter amount: ");
//        double amount = sc.nextDouble();
//
//        // Business rule: no negative or zero deposits
//        if (amount <= 0) {
//            System.out.println("Invalid amount.");
//            return;
//        }
//
//        balance += amount; // assignment + arithmetic operator
//        System.out.printf("Deposited. Balance: %.2f%n", balance);
//    }
//
//    // Withdraw method
//    static void withdraw(Scanner sc) {
//        System.out.print("Enter PIN: ");
//        int enteredPin = sc.nextInt();
//
//        // Business rule: PIN verification
//        if (enteredPin != pin) {
//            System.out.println("Incorrect PIN.");
//            return;
//        }
//
//        System.out.print("Enter amount: ");
//        double amount = sc.nextDouble();
//
//        // Business rules: valid amount & sufficient balance
//        if (amount <= 0 || amount > balance) {
//            System.out.println("Invalid or insufficient balance.");
//            return;
//        }
//
//        balance -= amount;
//        System.out.printf("Withdrawn. Balance: %.2f%n", balance);
//    }
//
//    // Change PIN method
//    static void changePin(Scanner sc) {
//        System.out.print("Enter current PIN: ");
//        int oldPin = sc.nextInt();
//
//        if (oldPin != pin) {
//            System.out.println("Incorrect PIN.");
//            return;
//        }
//
//        System.out.print("Enter new PIN: ");
//        int newPin = sc.nextInt();
//
//        // Simple validation
//        if (newPin == pin) {
//            System.out.println("New PIN cannot be same as old PIN.");
//            return;
//        }
//
//        pin = newPin;
//        System.out.println("PIN changed successfully.");
//    }
//
//    // Print balance method
//    static void printBalance() {
//        System.out.printf("Current Balance: %.2f%n", balance);
//    }
//}
