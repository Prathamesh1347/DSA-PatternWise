package com.nt.patterns;

import java.util.Scanner;

public class Pn35_RerverseAlphabetTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		char c = 'A';

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=i ; j++) {
				c++;
			
			}
			for(int j = 1; j<=i ; j++) {
			
				
				System.out.print(--c);
				
				
				
			}
			System.out.println();
		}
		
		sc.close();
	}


}
