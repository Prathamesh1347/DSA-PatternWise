package com.nt.patterns;

import java.util.Scanner;

public class Pn18_PalindromeNumberPyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= n-i ; j++) {
				System.out.print(" ");
			}
			for(int k = 1; k<= i ; k++) {
				System.out.print(k);
//				System.out.print(l--);
			}
			for(int l = i-1; l>= 1; l--) {
				System.out.print(l);
			}
			System.out.println();
			
			
			
			
			//// 
//			int l =1;
			
//			for(int i = 1 ; i<=n ; i++) {
//				for(int j = 1; j<= n-i ; j++) {
//					System.out.print(" ");
//				}
//				for(int k = 1; k<= 2*i-1 ; k++) {
//					System.out.print(l++);
////				System.out.print(l--);
//				}
//				System.out.println();
//				l =1;
		}
		sc.close();
	}
//	Enter N: 
//		5
//		    1
//		   121
//		  12321
//		 1234321
//		123454321


}
