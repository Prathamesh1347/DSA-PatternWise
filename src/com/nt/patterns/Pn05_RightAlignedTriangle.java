package com.nt.patterns;

import java.util.Scanner;

public class Pn05_RightAlignedTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
//			for(int j = i; j<= n ; j++) {   // before
			for(int j = i; j<= n-1 ; j++) { // after
				System.out.print("   ");
			}
			for( int k = 1; k <= i ; k++) {
				System.out.print(" * ");
			}
			
			
			
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}
//	Enter N: 
//		5
//		                * 
//
//		             *  * 
//
//		          *  *  * 
//
//		       *  *  *  * 
//
//		    *  *  *  *  * 



}
