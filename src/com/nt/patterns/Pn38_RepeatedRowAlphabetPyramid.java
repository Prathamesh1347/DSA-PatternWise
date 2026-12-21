package com.nt.patterns;

import java.util.Scanner;

public class Pn38_RepeatedRowAlphabetPyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		char c = 'A';
		for (int i = 1; i <= n; i++) {
//			char c2 = 'A';
			for (int j = 1; j <= n -i; j++) {
				System.out.print(" ");
				
			}
			for (int j = 1; j <= i; j++) {

				System.out.print(c);
			}
			c++;
			System.out.println();
		}
		

		sc.close();
	}


}
