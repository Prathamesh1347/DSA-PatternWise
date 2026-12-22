package com.nt.patterns;

import java.util.Scanner;

public class Pn15_InvertedNumberTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= n-i+1 ; j++) {
//				System.out.print( j);
				System.out.print( i);
			}
			System.out.println();
		}
		sc.close();
	}
//	Enter N: 
//		5
//		11111
//		2222
//		333
//		44
//		5


}
