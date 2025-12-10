package org.example;
import java.util.Scanner;
public class PrimeCheck {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isPrime(num)) {
            System.out.println(num + " is a Prime Number");
        } else {
            System.out.println(num + " is NOT a Prime Number");
        }
    }

    // Method to check if number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false; // 0, 1, negative → not prime

        for (int i = 2; i <= Math.sqrt(n); i++) { // loop till sqrt(n)
            if (n % i == 0) {
                return false; // divisible → not prime
            }
        }
        return true; // prime
    }
}