package Day2;

import java.util.HashMap;
import java.util.Scanner;

public class FrequencyOfWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a String to count the frequency of");
		Scanner sc= new Scanner(System.in);
		String str= sc.nextLine();
		HashMap <String,Integer>mpp=new HashMap<>();
		String temp="";

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) != ' ') { //Till we reach empty keep on adding
                temp += str.charAt(i);
            } 
            else {
                mpp.put(temp, mpp.getOrDefault(temp, 0) + 1);
                temp = "";
            }
        }

        // Add last word 
        if (!temp.equals("")) { //if temp isn't empty
            mpp.put(temp, mpp.getOrDefault(temp, 0) + 1);
        }

        System.out.println(mpp);
		
	}

}


//for(int i=0;i<str.length();i++) {
//	temp+=str.charAt(i);
//	if(str.charAt(i)==' ' && !mpp.containsKey(temp)) {
//		mpp.put(temp,mpp.getOrDefault(temp,0)+1);
//		temp="";
//	}else {
//		
//	}
//}
//System.out.println(mpp);