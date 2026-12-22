package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn09_InvertedPyradmid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
//			for(int j = 1; j<=2*i-1 ; j+=2) {// before
			for(int j = 1; j<=i-1 ; j++) {  // after
				System.out.print("   ");
				
			}
//			for(int k = 2*i; k<=2*n ; k++ ) { // before 
//				for(int k = 1; k<=(2*n-2*i)+1 ; k++ ) { // after
					for(int k = 1; k<=2*(n-i)+1 ; k++ ) { // after again 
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
