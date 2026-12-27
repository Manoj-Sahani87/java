package Searching.linearSearch;

import java.util.Arrays;

public class searchInString {
    public static void main(String[] args) {
        String name = "manoj";
        char target = 'n';
        System.out.println(search(name, target));
        System.out.println(Arrays.toString(name.toCharArray()));
    }

    static boolean search(String str, char target) {
        if (str.length() == 0) {
            return false;
        }

        for (int j = 0; j < str.length(); j++) {
            if (target == str.charAt(j)) {
                return true;
            }
        }
        return false;
    }
}