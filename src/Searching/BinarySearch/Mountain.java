package Searching.BinarySearch;

public class Mountain {
    public static void main(String[] args) {
        int[] arr = {0, 10, 5, 2};

        Mountain obj = new Mountain();
        int peakIndex = obj.peakIndexInMountainArray(arr);

        System.out.println("peak index : " + peakIndex);
        System.out.println("peak value : " + arr[peakIndex]);
    }

    public int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                // you are in dec part of array
                // this maybe the ans, but look at left
                // this is why end != mid -1
                end = mid;
            } else {
                // you are in asc part of array
                start = mid + 1; // because we know that mid+1 element > mid element
            }
        }
        return start;
    }
}