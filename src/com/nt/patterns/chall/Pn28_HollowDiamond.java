package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn28_HollowDiamond {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			System.out.print("*");
			if (i > 1) {
				for (int j = 1; j <= i * 2 - 3; j++) {
					System.out.print(" ");
				}
				System.out.print("*");
			}
			System.out.println();

		}
		for (int i = n - 1; i >= 1; i--) {

			for (int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			System.out.print("*");
			if (i > 1) {
				for (int j = 1; j <= 2 * i - 3; j++) {
					System.out.print(" ");
				}
				System.out.print("*");
			}
			System.out.println();

		}

		sc.close();
	}
	
	
//	Enter N: 
//		5
//		    *
//		   * *
//		  *   *
//		 *     *
//		*       *
//		 *     *
//		  *   *
//		   * *
//		    *

}
