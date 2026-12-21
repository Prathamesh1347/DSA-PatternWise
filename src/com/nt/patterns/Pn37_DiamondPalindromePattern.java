package com.nt.patterns;

import java.util.Scanner;

public class Pn37_DiamondPalindromePattern {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			char c = 'A';
			char c2 = 'A';
			for (int j = 1; j <= n -i; j++) {
				System.out.print(" ");
				
			}
			for (int j = 1; j <= i; j++) {

				System.out.print(c++);
			}
			for (int j = 1; j <= i-1; j++) {
				c2++;

				
			}
			for (int j = 1; j <= i-1; j++) {
				System.out.print(--c2);
			}
			System.out.println();
		}
		for (int i = 1; i <= n; i++) {
			char c = 'A';
			char c2 = 'A';
			for (int j = 1; j <= i; j++) {
				System.out.print(" ");
				
			}
			for (int j = 1; j <= n-i; j++) {

				System.out.print(c++);
			}
			for (int j = 1; j <= n-1-i; j++) {
				c2++;

				
			}
			for (int j = 1; j <= n-1-i; j++) {
				System.out.print(--c2);
			}
			System.out.println();
		}

		sc.close();
	}


}
