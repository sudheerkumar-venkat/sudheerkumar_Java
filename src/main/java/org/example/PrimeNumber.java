package org.example;

import java.util.Scanner;

import static org.apache.commons.math3.primes.Primes.isPrime;

public class PrimeNumber {

    public static void main(String[] args) {
        //printPrimeNumbers(5000); // Change the limit as needed
        Scanner inputValue = new Scanner(System.in);
        System.out.print("Enter a number to find all prime numbers up to that number:");
        printPrimes(inputValue.nextInt());
    }

 public static void printPrimes(int valueLimit){
        int count=0;
        for(int i=1;i<=valueLimit; i++){
            for(int j=2;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if (count==2)
                System.out.print(i + " ");
        }

 }

    public static void printPrimeNumbers(int limit) {
        System.out.println("Prime numbers up to " + limit + ":");
        for (int i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
