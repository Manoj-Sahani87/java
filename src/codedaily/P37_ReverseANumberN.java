package codedaily;

import java.util.Scanner;

public class P37_ReverseANumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int rev = 0;
        if (n <= 0) {
            System.out.println("Enter only positive value");
        } else {
            while (n != 0) {
                int digit = n % 10;
                rev = rev * 10 + digit;
                n /= 10;
            }
            System.out.println("Reverse number is : " + rev);
        }
        sc.close();
    }
}