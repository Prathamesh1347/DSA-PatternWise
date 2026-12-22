package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn19_IncreasingDecreasingNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		

		for(int i = 1 ; i<=n ; i++) {
			for(int j = i; j>= 1 ; j--) {
				System.out.print(j);
			}
			System.out.println();
		}
		sc.close();
	}
//	1
//	21
//	321
//	4321
//	54321

}
