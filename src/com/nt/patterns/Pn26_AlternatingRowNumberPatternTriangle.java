package com.nt.patterns;

import java.util.Scanner;

public class Pn26_AlternatingRowNumberPatternTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= n-i ; j++) {
				System.out.print(" ");
			}
			
			System.out.println();
		}
		sc.close();
	}

//	1
//	2 3
//	6 5 4
//	7 8 9 10
//	15 14 13 12 11
}
