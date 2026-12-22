package com.nt.patterns;

import java.util.Scanner;

public class Pn17_BinaryTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= i ; j++) {
			
				if((i+j )%2 ==0) {
					System.out.print(" 1 ");
					
				}else {
					System.out.print(" 0 ");
				}
				
				
//				if(j%2==0) {
//					System.out.print(" 0 ");
//					
//				}else {
//					System.out.print(" 1 ");
//				}
			}
			System.out.println();
		}
		sc.close();
	}
//	Enter N: 
//		5
//		 1 
//		 1  0 
//		 1  0  1 
//		 1  0  1  0 
//		 1  0  1  0  1 
//	Enter N: 
//		5
//		 1 
//		 0  1 
//		 1  0  1 
//		 0  1  0  1 
//		 1  0  1  0  1 
//	i+j == 6


}
