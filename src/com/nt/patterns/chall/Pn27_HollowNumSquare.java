package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn27_HollowNumSquare {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = 1; j<= n ; j++) {
				if(i==1||i==n ) {
				System.out.print(j);
				}else if(j==1 || j ==n) {
					System.out.print(i);
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		sc.close();
	}
//	Enter N: 
//		5
//		12345
//		22
//		33
//		44
//		12345


}
