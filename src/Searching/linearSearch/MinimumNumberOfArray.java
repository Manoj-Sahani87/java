package Searching.linearSearch;

public class MinimumNumberOfArray {
    public static void main(String[] args) {
        int[] nums = {18, 12, -7, 3, 14, 28};
        int ans = min(nums);
        System.out.println("Minimum number is : " + ans);
    }

    static int min(int[] arr) {
        if (arr.length == 0) {
            return -1;
        }

        int minVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < minVal) {
                minVal = arr[i];
            }
        }
        return minVal;
    }
}