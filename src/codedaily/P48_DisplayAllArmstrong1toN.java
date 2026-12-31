package codedaily;

import java.util.Scanner;

public class P48_DisplayAllArmstrong1toN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter only positive number : ");
        } else {
            for (int i = 1; i <= n; i++) {
                int count = 0;
                int sum = 0;
                int temp = i;

                while (temp != 0) {
                    count++;
                    temp /= 10;
                }

                temp = i;

                while (temp != 0) {
                    int digit = temp % 10;
                    sum += (int) Math.pow(digit, count);
                    temp /= 10;
                }

                if (sum == i) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}