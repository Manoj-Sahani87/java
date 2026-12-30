package codedaily;

import java.util.Scanner;

public class P47_CheckArmstrongNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter only number : ");
        } else {
            int count = 0;
            int sum = 0;
            int temp = n;

            while (temp != 0) {
                count++;
                temp /= 10;
            }
            temp = n;

            while (temp != 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, count);
                temp /= 10;
            }

            if (sum == n) {
                System.out.println("It is Armstrong number");
            } else {
                System.out.println("It is not Armstrong number");
            }
        }
        sc.close();
    }
}