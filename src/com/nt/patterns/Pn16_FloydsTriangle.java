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
//	Enter N: 
//		5
//		 1
//		 2 3
//		 4 5 6
//		 7 8 9 10
//		 11 12 13 14 15

}
