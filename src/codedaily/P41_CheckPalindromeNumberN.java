package codedaily;

import java.util.Scanner;

public class P41_CheckPalindromeNumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int original = n;
        int rev = 0;
        if (n <= 0) {
            System.out.println("Enter only positive value!!");
        } else {
            while (n != 0) {
                int digit = n % 10;
                rev = rev * 10 + digit;
                n /= 10;
            }
            if (rev == original) {
                System.out.println("It is palindrome");
            } else {
                System.out.println("It is not palindrome!!");
            }
        }
        sc.close();
    }
}