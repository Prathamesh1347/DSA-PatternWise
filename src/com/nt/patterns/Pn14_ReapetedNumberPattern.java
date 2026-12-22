package com.nt.patterns;

import java.util.Scanner;

public class Pn14_ReapetedNumberPattern {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= i ; j++) {
				System.out.print( i);
			}
			
			System.out.println();
		
		}
		
		sc.close();
	}
//	Enter N: 
//		5
//		1
//		22
//		333
//		4444
//		55555

}
