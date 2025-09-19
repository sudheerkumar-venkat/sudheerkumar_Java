package org.example;

import java.util.Scanner;

public class ReverseNumber {
	public static void main(String args[]) {
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter Number: ");
		int num = input.nextInt();
		//int rev =0;
		int temp;
		temp =num;
		
		//Approach -1
	/*	while(num!=0) {
			
			rev = rev*10+num%10;
			num = num/10;
		}*/
		StringBuffer sb = new StringBuffer(String.valueOf(num));
		 StringBuffer rev = sb.reverse();
		System.out.println("Buffer: "+sb.reverse());
		
		System.out.println("The reverse number:"+rev);
		
		/*if(temp == rev) {
			System.out.println("palendrome number: "+rev);
		}else {
			System.out.println("Normal number: "+rev);
		}*/
	}

}
