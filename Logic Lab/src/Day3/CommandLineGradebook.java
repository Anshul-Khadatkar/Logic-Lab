//package Day3;
//
//import java.util.Scanner;
//
//public class CommandLineGradebook {
//
//	static void printall(String[] names, int[] grades) {
//		for (int i = 0; i < names.length; i++) {
//			System.out.println(names[i] +" " + " "+ grades[i]);
//		}
//	}
//
////	static int Stats(String[] names, int []grades) {	
////		int topper= Integer.MIN_VALUE;
////		int average=0;
////		for(int i=0;i<grades.length;i++) {
////			if(grades[i]>topper) {
////				topper=grades[i];
////			}
////			average+=grades[i];
////		}
////		return topper; // best practice to return two things at once is using objects we can also use arraylist or array
////	}
//	static class Statistics {
//		int topper=Integer.MIN_VALUE;
//		int average=0;
//
//		Statistics( int[] grades) {
//			for (int i = 0; i < grades.length; i++) {
//				if (grades[i] > topper) {
//					topper = grades[i];
//				}
//				average += grades[i];
//			}
//			this.topper=topper;
//			this.average=average/grades.length;
//		}
//	}
//	static int search(String[] names, String target) {
//		for(int i=0;i<names.length;i++) {
//			if(names[i].equalsIgnoreCase(target)) {
//				return i; 
//			}
//		}
//		return -1;		
//	}
//	static void curveGrades(int[] grades) {
//	    for (int i = 0; i < grades.length; i++) {
//	        if (grades[i] <= 95) {
//	            grades[i] += 5;
//	        } else {
//	            grades[i] = 100;
//	        }
//	    }
//	}
//	static void printMenu () {
//		System.out.println("Enter one of the menu choices \n 1. Print all\r\n"
//				+ "2. Print topper\r\n"
//				+ "3. Class average\r\n"
//				+ "4. Search by name (case-insensitive)\r\n"
//				+ "5. Curve grades by +5 (cap at 100)\r\n"
//				+ "6. Exit");
//	}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		System.out.println("Enter the number of students");
//		Scanner sc = new Scanner(System.in);
//		int n = sc.nextInt();
//		sc.nextLine(); // This consumes leftover newline since the nextInt() leaves a line which nextInt() reads
//		String[] names = new String[n];
//		int[] grades = new int[n];
//		for (int i = 0; i < n; i++) {
//			System.out.println("Enter the full name of " + (i+1) + "Student"); //If here no brackets are used instead of calculaton concatenation takes place
//			names[i] = sc.nextLine();
//			System.out.println("Enter the Grade from 0-100 of" + i + "Studenrt");
//			grades[i] = sc.nextInt();
//			sc.nextLine();
//		}
//		
//		boolean check=true;
//		while(check) {
//			printMenu();
//			int x=sc.nextInt();
//			sc.nextLine(); // This consumes leftover newline since the nextInt() leaves a line which nextInt() reads use after nextInt if next input is of line 
//			switch (x) {
//			case 1: {
//				printall(names, grades);
//				break;
//			} case 2:{
//				Statistics s1= new Statistics(grades);    //This is done because you are using curve function that changes the grades so to recalculate the average and topper this is needed
//				System.out.println("The topper is " + s1.topper);
//				break;
//			} case 3: {
//				Statistics s1= new Statistics(grades);
//				System.out.println("The average is " + s1.average);
//				break;
//				
//			} case 4: {
//				System.out.println("Enter the name you need to search");
//				String target =sc.nextLine();
//				int val= search(names ,target);
//				if (val == -1) {
//				    System.out.println("Name not found");
//				} else {
//				    System.out.println("Name found and its grade is " + grades[val]);
//				}
//
//				break;
//			} case 5: {
//				curveGrades(grades);
//				break;
//			} case 6:{
//				check=false;
//				System.out.println("Exiting...");
//				break;
//			}
//			default:
//				throw new IllegalArgumentException("Unexpected value: " + x);
//			}
//		}
//
//	}
//
//}


//Above code is 90% correct read for logic i applied that time (Note for me)
package Day3;

import java.util.Scanner;

public class CommandLineGradebook {

    /**
     * Prints all student names with their grades.
     */
    static void printAll(String[] names, int[] grades) {
        System.out.print("All: ");
        for (int i = 0; i < names.length; i++) {
            System.out.print(names[i] + "(" + grades[i] + ")");
            if (i < names.length - 1) System.out.print(", ");
        }
        System.out.println();
    }

    /**
     * Helper class to calculate topper and class average.
     */
    static class Statistics {
        int topperIndex = 0;
        double average = 0.0;

        Statistics(String[] names, int[] grades) {
            int sum = 0;
            int max = grades[0];

            for (int i = 0; i < grades.length; i++) {
                sum += grades[i];
                if (grades[i] > max) {
                    max = grades[i];
                    topperIndex = i;
                }
            }
            this.average = (double) sum / grades.length; // FIX: double average
        }
    }

    /**
     * Searches a student by name (case-insensitive).
     */
    static int search(String[] names, String target) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Curves grades by +5, capped at 100.
     */
    static void curveGrades(int[] grades) {
        for (int i = 0; i < grades.length; i++) {
            grades[i] = Math.min(grades[i] + 5, 100);
        }
        System.out.println("Grades curved by +5");
    }

    /**
     * Prints menu options.
     */
    static void printMenu() {
        System.out.println("""
                1. Print all
                2. Print topper
                3. Class average
                4. Search by name
                5. Curve grades
                6. Exit
                """);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of students");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];
        int[] grades = new int[n];

        for (int i = 0; i < n; i++) {

            // FIX: empty name validation
            while (true) {
                System.out.println("Enter full name of student " + (i + 1));
                names[i] = sc.nextLine();
                if (!names[i].trim().isEmpty()) break;
                System.out.println("Name cannot be empty.");
            }

            // FIX: grade bounds validation
            while (true) {
                System.out.println("Enter grade (0–100)");
                int g = sc.nextInt();
                sc.nextLine();
                if (g >= 0 && g <= 100) {
                    grades[i] = g;
                    break;
                }
                System.out.println("Invalid grade. Try again.");
            }
        }

        // FIX: while(true) as required
        while (true) {
            printMenu();
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> printAll(names, grades);

                case 2 -> {
                    Statistics s = new Statistics(names, grades);
                    System.out.println("Topper: " +
                            names[s.topperIndex] + "(" + grades[s.topperIndex] + ")");
                }

                case 3 -> {
                    Statistics s = new Statistics(names, grades);
                    System.out.printf("Average: %.2f%n", s.average); // FIX: format
                }

                case 4 -> {
                    System.out.println("Enter name to search");
                    String target = sc.nextLine();
                    int idx = search(names, target);
                    if (idx == -1)
                        System.out.println("Name not found");
                    else
                        System.out.println("Found: " + names[idx] + "(" + grades[idx] + ")");
                }

                case 5 -> curveGrades(grades);

                case 6 -> {
                    System.out.println("Exiting...");
                    break;
                }

                // FIX: continue instead of exception
                default -> {
                    System.out.println("Invalid choice. Try again.");
                    continue;
                }
            }
            if (choice == 6) break;
        }

        sc.close();
    }
}
