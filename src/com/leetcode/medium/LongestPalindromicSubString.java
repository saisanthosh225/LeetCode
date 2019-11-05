package com.leetcode.medium;

public class LongestPalindromicSubString {
    public static void main(String[] args) {
        String s = "abcba";
        System.out.print(longestPalindrome(s));
    }

    private static String longestPalindrome(String s) {
        int n = s.length();
        boolean[][] table = new boolean[n][n];
        int maxLength = 0;
        int start = 0;
        // for length 1
        for (int i = 0; i < n; i++) {
            table[i][i] = true;
            maxLength = 1;
        }

        // for length greater than 2
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i+1)) {
                table[i][i+1] = true;
                start = i;
                maxLength = 2;
            }
        }

        //for length greater than 2
        for (int k = 3; k <= n; k++) {
            for (int i = 0; i < n - k + 1; i++) {
                int j = i + k - 1;
                if (table[i+1][j-1] && s.charAt(i) == s.charAt(j)) {
                    table[i][j] = true;
                    start = i;
                    maxLength = k;
                }
            }
        }

        return s.substring(start, start + maxLength);
    }
}
