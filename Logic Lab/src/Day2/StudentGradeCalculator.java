package Day2;

import java.util.Scanner;

public class StudentGradeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the Marks of 5 Subjects");
		Scanner sc= new Scanner(System.in);
		int sum=0;
		for(int i=0;i<5;i++) {
			sum+=sc.nextInt();
		}
		int percentage=(sum*100)/500;
		if(percentage>=90) {
			System.out.println("You have scored A grade");
		}else if(75<=percentage && percentage<90){
			System.out.println("You have scored B grade");
		}else if(60<= percentage && percentage<75) {
			System.out.println("You have scored C grade");
		}else if(40<= percentage && percentage<60) {
			System.out.println("You have scored D grade");
		}else {
			System.out.println("You have scored F grade");
		}
	}

}
