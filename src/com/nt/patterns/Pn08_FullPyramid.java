package com.nt.patterns;

import java.util.Scanner;

public class Pn08_FullPyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=n-i ; j++) {
				System.out.print("   ");
				
			}
			for(int k = 1; k<=2*i-1 ; k++ ) {
				System.out.print(" * ");
			}
			
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}
//	O/p =>
//
//5
//             * 
//
//          *  *  * 
//
//       *  *  *  *  * 
//
//    *  *  *  *  *  *  * 
//
// *  *  *  *  *  *  *  *  * 


}
