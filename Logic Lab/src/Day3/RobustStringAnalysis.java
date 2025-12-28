package Day3;

import java.util.Scanner;

public class RobustStringAnalysis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a String");
		Scanner sc = new Scanner(System.in);
		String sentence; // Declared here since there should not be block scoped errors
		do {
			sentence = sc.nextLine();
			if (sentence.isBlank())
				System.out.println("Enter a valid sentence"); // isBlank() Empty OR only spaces (" ")
		} while (sentence.isBlank()); //" " is counted as not empty

//		String[] words = sentence.split(" "); //This breaks the string but also counts number as string 

//		for (String it : words) {
//			System.out.println(it);
//		}

//		Number of words (split by whitespace).
//		Number of sentences (. ! ?).
//		Longest word.
//		Count of digits vs letters (use Character.isDigit, Character.isLetter).
//		Frequency of each vowel (a, e, i, o, u) case-insensitive.

		int words = 0;
		int sentences = 0;
		int digits = 0;
		int letters = 0;
		int[] vowels = new int[5];
		String nonNumString="";
//		String checker="";
		for (int i = 0; i <sentence.length(); i++) {
			char ch = sentence.charAt(i);
			
			if(Character.isLetter(ch) || ch==' ') {
				nonNumString+=ch;
			}
			if (ch == '?' || ch == '.' || ch == '!')
				sentences += 1;

			if (Character.toLowerCase(ch) == 'a') {
				vowels[0] += 1;
			} else if (Character.toLowerCase(ch) == 'e') {
				vowels[1] += 1;
			} else if (Character.toLowerCase(ch) == 'i') {
				vowels[2] += 1;
			} else if (Character.toLowerCase(ch) == 'o') {
				vowels[3] += 1;
			} else if (Character.toLowerCase(ch) == 'u') {
				vowels[4] += 1;
			}
			
			if (Character.isLetter(ch)) {
//				System.out.println(checker);
//				checker+=ch;
				letters += 1;
			} else if (Character.isDigit(ch)) {
				digits += 1;
			}
		}
		String temp="";
		String longest="";
		for(int i=0;i<nonNumString.length();i++) {
			char ch=nonNumString.charAt(i);
//			temp+=ch;
//			if(ch==' ') {
//				if(temp.length() > longest.length()) {
//					longest=temp;
//				}
//				temp="";
//			}
//			if(ch==' ')words+=1;
			//Below is better logic for the same thing.
			if (ch != ' ') {
                temp += ch;
            } else {
                words++;
                if (temp.length() > longest.length()) {
                    longest = temp;
                }
                temp = "";
            }
			
		}
		if (temp.length() > longest.length()) { //This because the last word is missed
		    longest = temp;
		}
		
		
		System.out.println(
				 "Words: "+(words+1)+"\r\n" //+1 since by counting by spaces the last word is missed 
				+ "Sentences:"+sentences+"\r\n"
				+ "Digits:"+digits+" \r\n"
				+ " Letters: "+letters+"\r\n"
				+ "Longest word: "+longest+"\r\n"
				+ "Vowel freq: a="+vowels[0]+" e="+vowels[1]+" i="+vowels[2]+" o="+vowels[3]+" u="+vowels[4]+"");
		
		
	}

}

//import java.util.Scanner;
//
//public class RobustStringAnalytics {
//
//    // Method to count vowels: a e i o u
//    static int[] countVowels(String s) {
//        int[] v = new int[5]; // a e i o u
//
//        for (int i = 0; i < s.length(); i++) {
//            char ch = Character.toLowerCase(s.charAt(i));
//            switch (ch) {
//                case 'a': v[0]++; break;
//                case 'e': v[1]++; break;
//                case 'i': v[2]++; break;
//                case 'o': v[3]++; break;
//                case 'u': v[4]++; break;
//            }
//        }
//        return v;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        String text;
//
//        // do-while → force at least one input
//        do {
//            System.out.println("Enter a line of text:");
//            text = sc.nextLine();
//        } while (text.isBlank());
//
//        int words = 0;
//        int sentences = 0;
//        int digits = 0;
//        int letters = 0;
//
//        String longestWord = "";
//        String currentWord = "";
//
//        for (int i = 0; i < text.length(); i++) {
//            char ch = text.charAt(i);
//
//            // Count sentences
//            if (ch == '.' || ch == '!' || ch == '?') {
//                sentences++;
//            }
//
//            // Count digits & letters
//            if (Character.isDigit(ch)) {
//                digits++;
//            }
//            if (Character.isLetter(ch)) {
//                letters++;
//                currentWord += ch; // build word
//            } else {
//                // word break
//                if (!currentWord.isEmpty()) {
//                    words++;
//                    if (currentWord.length() > longestWord.length()) {
//                        longestWord = currentWord;
//                    }
//                    currentWord = "";
//                }
//            }
//        }
//
//        // Handle last word (if string doesn't end with space/punctuation)
//        if (!currentWord.isEmpty()) {
//            words++;
//            if (currentWord.length() > longestWord.length()) {
//                longestWord = currentWord;
//            }
//        }
//
//        int[] vowels = countVowels(text);
//
//        // Output
//        System.out.println("Words: " + words);
//        System.out.println("Sentences: " + sentences);
//        System.out.println("Digits: " + digits + ", Letters: " + letters);
//        System.out.println("Longest word: \"" + longestWord + "\"");
//        System.out.println(
//            "Vowel freq: a=" + vowels[0] +
//            " e=" + vowels[1] +
//            " i=" + vowels[2] +
//            " o=" + vowels[3] +
//            " u=" + vowels[4]
//        );
//    }
//}

