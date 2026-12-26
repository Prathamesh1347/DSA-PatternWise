package com.nt.patterns.chall;
import java.util.Scanner;

public class Pn40_AlphabetXPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            // Character changes according to the row
            char ch = (char) ('A' + i - 1);

            for (int j = 1; j <= n; j++) {

                // First diagonal
                if (i == j) {
                    System.out.print(ch + " ");
                }

                // Second diagonal
                else if (i + j == n + 1) {
                    System.out.print(ch + " ");
                }

                // Empty spaces
                else {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
//	5	
//	A   A
//	 B B 
//	  C  
//	 D D 
//	E   E  // o/p expected 
}



//package com.nt.patterns.chall;
//
//import java.util.Scanner;
//
//public class Pn40_AlphabetXPattern {
//	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter N: ");
//		int n = sc.nextInt();
//		char c = 'A';
//		char c2 = 'A';
//
//		for (int i = 1; i <= n; i++) {
//			for (int j = 1; j <= n ; j++) {
//				if(i==j) {
//					System.out.print(c++);
//				}
//				else if(i+j==n+1) {
//					System.out.print(c2++);
//				}else if( n/2+1 == i && n/2+1 ==j ) {
//					c2++;
//				}
//				else {
//					System.out.print(" ");
//				}
//			}
//			
//			System.out.println();
//		}
//		
//		sc.close();
//	}
//	5
//	A   A
//	 B B 
//	  C  
//	 C D 
//	D   E  // o/p?

	
//	5	
//	A   A
//	 B B 
//	  C  
//	 D D 
//	E   E  // o/p expected 
//}

//
//package com.nt.patterns;
//
//import java.util.Scanner;
//
//public class Pn40_AlphabetXPattern {
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter N: ");
//        int n = sc.nextInt();
//
//        for (int i = 1; i <= n; i++) {
//
//            // Same alphabet character for each row
//            char ch = (char) ('A' + i - 1);
//
//            for (int j = 1; j <= n; j++) {
//
//                // Primary diagonal OR secondary diagonal
//                if (i == j || i + j == n + 1) {
//                    System.out.print(ch + " ");
//                } else {
//                    System.out.print("  ");
//                }
//            }
//
//            System.out.println();
//        }
//
//        sc.close();
//    }
//}


//package com.nt.patterns;
//
//import java.util.Scanner;
//
//public class Pn39_HollowAlphabetSquare {
//
//    public static void main(String[] args) {
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Enter N: ");
//        int n = sc.nextInt();
//
//        char c2 = 'A';
//
//        for (int i = 1; i <= n; i++) {
//
//            char c1 = 'A';
//
//            for (int j = 1; j <= n; j++) {
//
//                if (i == 1 || i == n) {
//
//                    System.out.print(c1++ + " ");
//
//                } else if (j == 1 || j == n) {
//
//                    System.out.print(++c2 + " ");
//
//                } else {
//
//                    System.out.print("  ");
//                }
//            }
//
//            System.out.println();
//        }
//
//        sc.close();
//    }
//}

