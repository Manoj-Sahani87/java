package Searching.BinarySearch;

public class SplitArray {
    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 10, 8};
        System.out.println(splitArray(arr, 2));
    }
    public static int splitArray(int[] nums, int m){
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length; i++){
            start = Math.max(start, nums[i]);
            // In this end of the loop this will contain the max item from the array
            end += nums[i];
        }
        while (start < end){
            int mid = start + (end - start) / 2;
            // hwo many calculate can divide with max sum
            int sum = 0;
            int pieces = 1;
            for (int num : nums){
                if (sum + num > mid){
                    // cannot add this subArray, make new one
                    // add num in new subArray, then sum = num
                    sum = num;
                    pieces++;
                }else{
                    sum += num;
                }
            }

            if (pieces > m){
                start = mid + 1;
            }else {
                end = mid;
            }
        }
        return end; // here start == end
    }
}
