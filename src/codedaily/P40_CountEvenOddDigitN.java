package codedaily;

import java.util.Scanner;

public class P40_CountEvenOddDigitN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int evenCount = 0;
        int oddCount = 0;
        if (n <= 0) {
            System.out.println("Enter only positive number!!");
        } else {
            while (n != 0) {
                int digit = n % 10;
                if (digit % 2 == 0) {
                    evenCount++;
                } else {
                    oddCount++;
                }
                n /= 10;
            }
            System.out.println("Even digits : " + evenCount);
            System.out.println("Odd digits : " + oddCount);
        }
        sc.close();
    }
}