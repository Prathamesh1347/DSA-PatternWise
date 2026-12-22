package com.nt.patterns.chall;
// chall --> Initial void extra spaces
import java.util.Scanner;

public class Pn04_LeftAlignedInvertedTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
//			for(int j = 1; j<=i ; j++) { soln is below !
			
				for(int j = 1; j<=i-1 ; j++) {
				System.out.print("   ");
			}
			for( int k = i; k <= n ; k++) {
				System.out.print(" * ");
			}
			
			
			
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}
//	Enter N: 
//		5
//		    *  *  *  *  * 
//
//		       *  *  *  * 
//
//		          *  *  * 
//
//		             *  * 
//
//		                *   // how to do without vacant by first row ! 


	

}
