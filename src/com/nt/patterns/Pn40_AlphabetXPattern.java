package com.nt.patterns;

import java.util.Scanner;

public class Pn40_AlphabetXPattern {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		char c = 'A';
		char c2 = 'A';

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n ; j++) {
				if(i==j) {
					System.out.print(c++);
				}
				else if(i+j==6) {
					System.out.print(c2++);
				}else if( n/2+1 == i && n/2+1 ==j ) {
					c2++;
				}
				else {
					System.out.print(" ");
				}
			}
			
			System.out.println();
		}
		
		sc.close();
	}


}
