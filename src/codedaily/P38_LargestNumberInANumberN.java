package codedaily;

import java.util.Scanner;

public class P38_LargestNumberInANumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int largest = 0;
        if (n <= 0) {
            System.out.println("Enter only positive number!!");
        } else {
            while (n != 0) {
                int digit = n % 10;
                if (digit >= largest) {
                    largest = digit;
                }
                n /= 10;
            }
            System.out.println("Largest digit is : " + largest);
        }
        sc.close();
    }
}