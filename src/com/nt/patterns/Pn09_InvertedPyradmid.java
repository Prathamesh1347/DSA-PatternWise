package com.nt.patterns;

import java.util.Scanner;

public class Pn09_InvertedPyradmid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=2*i-1 ; j+=2) {
				System.out.print("   ");
				
			}
			for(int k = 2*i; k<=2*n ; k++ ) {
				System.out.print(" * ");
			}
			
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}
	
//	Enter N: 
//		5
//		    *  *  *  *  *  *  *  *  * 
//
//		       *  *  *  *  *  *  * 
//
//		          *  *  *  *  * 
//
//		             *  *  * 
//
//		                * 

	
}
