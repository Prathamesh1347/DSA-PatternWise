package com.nt.patterns;

import java.util.Scanner;

public class Pn16_FloydsTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		int k =1;

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= i ; j++) {
				System.out.print(" "+k++);
			}
			System.out.println();
		}
		sc.close();
	}

}
