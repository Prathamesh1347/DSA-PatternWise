package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn26_AlternatingRowNumberPatternTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		int num = 1;
		for (int i = 1; i <= n; i++) {
			if (i % 2 == 0) {
				for (int j = 1; j <= i; j++) {
					System.out.print(num + " ");
					num++;
				}

			} else {
				int start = num + i - 1;
				for (int j = 1; j <= i; j++) {
					System.out.print(start-- + " ");
					num++;
				}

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
