package Day2;

import java.util.ArrayList;
import java.util.Scanner;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a Sentence");
		Scanner sc= new Scanner(System.in);
		String str=sc.nextLine();
		ArrayList<String>arr=new ArrayList<>();
		String temp=" ";
		for(int i=0;i<str.length();i++) {
			temp+=str.charAt(i);
			if(str.charAt(i)==' ' || i==str.length()-1) {				
				arr.add(temp);
				arr.add(" ");
			    temp="";
			}
		}
		for(int i=0;i<arr.size();i++) {
			String reverse =new StringBuilder(arr.get(i)).reverse().toString();
			arr.set(i,reverse);
		}
		String ans="";
		for(int i=0;i<arr.size();i++) {
			ans+=arr.get(i);
		}
		System.out.println("The Reversed String is "+ans);
	}

}
