package com.nt.patterns;

import java.util.Scanner;

public class Pn02_RightAngledTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
//		System.out.println("Enter : ");
//		int w = sc.nextInt();
		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=i ; j++) {
				System.out.print(" * ");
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
//		 *  *  * 
//
//		 *  *  *  * 
//
//		 *  *  *  *  * 


}
