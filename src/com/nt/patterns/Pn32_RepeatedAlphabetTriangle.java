package com.nt.patterns;

import java.util.Scanner;

public class Pn32_RepeatedAlphabetTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<=n ; j++) {
				if(n/2+1==i || n/2+1 ==j) {
				System.out.print("*");
			}else {
				System.out.print(" ");
			}
			}
			
			
			
			System.out.println();
		}
		
		sc.close();
	}


}
