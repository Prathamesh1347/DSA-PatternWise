package com.nt.patterns;

import java.util.Scanner;

public class Pn01_Square {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length: ");
		int l = sc.nextInt();
		System.out.println("Enter Width: ");
		int w = sc.nextInt();
		
		for(int i = 1 ; i<=l ; i++) {
			for(int j = 1; j<=w ; j++) {
				System.out.print(" * ");
			}
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}
//	Enter Length: 
//		5
//		Enter Width: 
//		5
//		 *  *  *  *  * 
//
//		 *  *  *  *  * 
//
//		 *  *  *  *  * 
//
//		 *  *  *  *  * 
//
//		 *  *  *  *  * 


}
