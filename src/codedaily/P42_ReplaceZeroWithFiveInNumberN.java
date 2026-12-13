package codedaily;

import java.util.Scanner;

public class P42_ReplaceZeroWithFiveInNumberN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value : ");
        int n = sc.nextInt();
        int result = 0;
        int place = 1;
        if (n <= 0) {
            System.out.println("Enter only positive number!!");
        } else {
            while (n != 0) {
                int digit = n % 10;
                if (digit == 0) {
                    digit = 5;
                }
                result += digit * place;
                place *= 10;
                n /= 10;
            }
            System.out.println("New number is : " + result);
        }
        sc.close();
    }
}