package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn22_ConiIncPyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		
		int l = 1;
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= n-i ; j++) {
				System.out.print("     ");
			}
			for(int j = 1; j<= i ; j++) {
				System.out.print("    "+l++);
			}
			System.out.println();
		}
		
	}

}
