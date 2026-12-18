package com.nt.patterns;

import java.util.Scanner;

public class Pn06_HollowRightAngledTriangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=i ; j++) {
				if( i==n ||  j ==1 || i ==j) {
					System.out.print(" * ");
				}else {
				System.out.print("   ");
				}
//				if()
//				System.out.print("   ");
//			}
//		
			}
			
			System.out.println();
			System.out.println();
		}
		
		sc.close();

	}
//	Enter N: 
//		5
//		 * 
//
//		 *  * 
//
//		 *     * 
//
//		 *        * 
//
//		 *  *  *  *  * 


}
