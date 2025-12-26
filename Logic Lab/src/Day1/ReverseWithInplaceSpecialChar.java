package Day1;

import java.util.Scanner;

public class ReverseWithInplaceSpecialChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter a Word to reverse");
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		StringBuilder sb = new StringBuilder(str);
		int j = str.length() - 1;
//		for (int i = 0; i < str.length() / 2; i++) {
//			if (Character.isLetter(sb.charAt(i))) { // Character.isAlphabetic
//				char temp = sb.charAt(i);
//				sb.setCharAt(i, sb.charAt(j));
//				sb.setCharAt(j, temp);
//				j--;
//			} else {
//				i++;
//			}
//
//		}
		for (int i = 0; i < j; i++) {

            if (!Character.isLetter(sb.charAt(i))) {
                continue;
            }

            while (!Character.isLetter(sb.charAt(j)) && i < j) {
                j--;
            }

            if (i < j) {
                char temp = sb.charAt(i);
                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, temp);
                j--;
            }
        }
		System.out.println("The reversed String is :" + sb);
	}

}
