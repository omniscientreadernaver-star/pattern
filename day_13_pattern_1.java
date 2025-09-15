package com.codegnan.pattern;

import java.util.Scanner;

public class day_13_pattern_1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=5;//sc.nextInt();
		//outer for loop talks about rows here i as a row
		//inner for loop talks about columns here j as a column
		
		/*for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print("* ");
			}
			System.out.println("");
		}*/
		
		//Q1
		/*for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				System.out.print(j);
			}
			System.out.println(" ");
		}*/
		
		//Q2
		/*for(int i=1;i<=n;i++) {
			for(int j=n;j>0;j--) {
				System.out.print((6-j)+" ");
			}
			System.out.println(" ");
		}*/
		
		
		//Q3
		/*for(int i=1;i<=n;i++) {
			for(int j=n;j>0;j--) {
				System.out.print(i+" ");
			}
			System.out.println(" ");
		}*/
		
		
		//Q4
		/*for(int i=1;i<=n;i++) {
			for(int j=n;j>0;j--) {
				System.out.print((6-i)+" ");
			}
			System.out.println(" ");
		}*/
		
		//Q5
		/*for(int i=1;i<=n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print((char)(97+j)+" ");
			}
			System.out.println(" ");
		}*/
		
		//Q6
		for(int i=1;i<=n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print((char)(101-j)+" ");
			}
			System.out.println(" ");
		}
		
		//Q8
		/*for(int i=1;i<=n;i++) {
			for(int j=0;j<i;j++) {
				System.out.print("* ");
			}
			System.out.println(" ");
		}*/
		
		
		sc.close();
	}


}
