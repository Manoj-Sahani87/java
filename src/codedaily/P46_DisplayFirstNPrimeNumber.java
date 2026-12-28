package codedaily;

import java.util.Scanner;

public class P46_DisplayFirstNPrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();

        int count = 0;
        int num = 2;

        while (count < n) {
            boolean isPrime = true;

            for (int j = 2; j < num; j++) {
                if (num % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }
            num++;
        }
        System.out.println();
        sc.close();
    }
}