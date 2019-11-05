package com.leetcode.medium;

public class MinSwaps {
    public static void main(String a[]) {
        System.out.println(minSwaps("baaabbaabbba"));
    }

    private static int minSwaps(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        return Math.min(leftSwaps(s), rightSwaps(s));
    }

    private static int leftSwaps(String s) {
        int result = 0;
        int start = 0;
        char[] arr = s.toCharArray();
        while (start + 2 < arr.length) {
            char current = arr[start];
            char second = arr[start + 1];
            char third = arr[start + 2];
            if (second == current && third == current) {
                if (arr[start] == 'a') {
                    arr[start] = 'b';
                } else {
                    arr[start] = 'a';
                }
                result++;
            } else {
                start++;
            }
        }
        return result;
    }

    private static int rightSwaps(String s) {
        int result = 0;
        int start = 0;
        char[] arr = s.toCharArray();
        while (start + 2 < arr.length) {
            char current = arr[start];
            char second = arr[start + 1];
            char third = arr[start + 2];
            if (second == current && third == current) {
                if (arr[start + 2] == 'a') {
                    arr[start + 2] = 'b';
                } else {
                    arr[start + 2] = 'a';
                }
                result++;
            } else {
                start++;
            }
        }
        return result;
    }
}
