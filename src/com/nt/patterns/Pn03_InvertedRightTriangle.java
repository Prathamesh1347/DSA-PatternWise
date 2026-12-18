package com.nt.patterns;

import java.util.Scanner;

public class Pn03_InvertedRightTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = i; j<=n ; j++) {
//				for (int j = 1; j <= n-i+1; j++)
				System.out.print(" * ");
			}
			System.out.println();
			System.out.println();
		}
		
		sc.close();
	}

}
// O/P =>

//*  *  *  * 
//
//*  *  * 
//
//*  * 
//
//* 

