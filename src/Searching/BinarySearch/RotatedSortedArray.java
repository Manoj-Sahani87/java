package Searching.BinarySearch;

// https://leetcode.com/problems/search-in-rotated-sorted-array/
public class RotatedSortedArray {
    public static void main(String[] args) {
        RotatedSortedArray obj = new RotatedSortedArray();
        int[] num = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int ans = obj.search(num, target);
        System.out.println(ans);
    }

    public int search(int[] num, int target) {
        int start = 0;
        int end = num.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (num[mid] == target) {
                return mid;
            }
            // left half sorted array is sorted ?
            if (num[start] <= num[mid]) {
                if (target >= num[start] && target < num[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else { // right half sorted array is sorted ?
                if (target > num[mid] && target <= num[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
}