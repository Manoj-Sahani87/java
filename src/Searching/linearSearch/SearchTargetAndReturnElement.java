package Searching.linearSearch;

public class SearchTargetAndReturnElement {
    public static void main(String[] args) {
        int[] num = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        int target = 19;
        int ans = linerSearch(num, target);
        System.out.println(ans);
    }

    // search the target and return the element
    static int linerSearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }

        for (int element : arr) {
            // check for element at every index if it is = target
            if (element == target) {
                return element;
            }
        }
        return -1;
    }
}