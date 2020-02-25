package com.leetcode.medium;

import java.lang.Math;
import java.util.HashMap;
import java.util.Map;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.print(longestSubstring(s));
    }

    private static int longestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        char[] chars = s.toCharArray();
        int start = 0;
        int max = 0;
        Map<Character, Integer> charMap = new HashMap<>();
        for (int i = 0; i < chars.length; i++) {
            if (charMap.containsKey(chars[i]) && charMap.get(chars[i]) >= start) {
                start = charMap.get(chars[i]) + 1;
            }

            charMap.put(chars[i], i);
            max = Math.max(max, i - start + 1);
        }

        return max;
    }
}
