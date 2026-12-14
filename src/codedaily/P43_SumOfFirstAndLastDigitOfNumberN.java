package codedaily;

import java.util.Scanner;

public class P43_SumOfFirstAndLastDigitOfNumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter only positive number!!");
        } else {
            int last = n % 10;

            while (n >= 10) {
                n /= 10;
            }
            int first = n;
            System.out.println("Sum of First and last digit : " + (first + last));
        }
        sc.close();
    }
}