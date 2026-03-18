package com.palindorme;

import java.util.Scanner;

public class UseCasePalindromeCheckerApp {
    public static void main(String[] args) {
        System.out.println("welcome palindrome"); // Your Step 1 message

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String input = sc.nextLine();

        // Simple Palindrome Logic
        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equalsIgnoreCase(reversed)) {
            System.out.println("It is a Palindrome");
        }
        else {
            System.out.println("Not a Palindrome");
        }
    }

}
