package org.example;

import java.util.Scanner;

public class Check_PrimeOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the Number to Check, it is prime or not: ");
		int num = sc.nextInt();
		int count=0;
		for(int i=1;i<=num;i++) {
			if(num%i==0) {
				count++;
			}//if
		}//for
		;
		if(count == 2) {
			System.out.println(num+" is a Prime Number");
		}else {
			System.out.println(num+" is not a prime number");
		}

	}

}
