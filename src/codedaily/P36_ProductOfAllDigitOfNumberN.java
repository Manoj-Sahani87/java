package codedaily;

import java.util.Scanner;

public class P36_ProductOfAllDigitOfNumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your value : ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Enter only positive value!!");
        } else {
            int product = 1;
            while (n != 0) {
                int digit = n % 10;
                product *= digit;
                n /= 10;
            }
            System.out.println(product);
        }
        sc.close();
    }
}