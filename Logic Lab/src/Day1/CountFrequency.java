package Day1;

import java.util.HashMap;
import java.util.Scanner;

public class CountFrequency {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a String to get frequency of ");
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		StringBuilder sb=new StringBuilder(str);
		
		//Create an basic hashmap to understand frequency of characters
		HashMap <Character,Integer> map= new HashMap<>();
		 for(int i=0;i<sb.length();i++) {
			 char ch=sb.charAt(i);
			 if('a'<=ch && ch<='z') {
				 map.put(ch,map.getOrDefault(ch,0)+1 );
			 }
		 }
		 for(char ch:map.keySet()) {
			 System.out.println(ch+":"+map.get(ch)+" ");
		 }
	}
	//Used a basic hashmap and stringbuilders to calculate frequency in a string
}
