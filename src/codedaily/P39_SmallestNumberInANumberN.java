package codedaily;

import java.util.Scanner;

public class P39_SmallestNumberInANumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int smallest = 9;
        if (n <= 0) {
            System.out.println("Enter only positive number!!");
        } else {
            while (n != 0) {
                int digit = n % 10;
                if (digit < smallest) {
                    smallest = digit;
                }
                n /= 10;
            }
            System.out.println("Smallest digit is : " + smallest);
        }
        sc.close();
    }
}