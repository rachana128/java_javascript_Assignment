package org.example;
import java.util.Scanner;
public class FactorialRecursion {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        long result = factorial(num);
        System.out.println("Factorial of " + num + " = " + result);
    }

    // Recursive method to calculate factorial
    public static long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base condition
        }
        return n * factorial(n - 1); // Recursive step
    }
}