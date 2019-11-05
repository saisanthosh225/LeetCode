package com.leetcode.medium;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PhoneNumberCombinations {
    public static void main(String a[]) {
        System.out.println(letterCombinations("23"));
    }

    private static List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        String[] table = { "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz" };
        int n = digits.length();
        Queue<String> queue = new LinkedList<>();
        queue.add("");
        char[] digitArray = digits.toCharArray();
        while(!queue.isEmpty()) {
            String item = queue.remove();
            if (item.length() == n) {
                result.add(item);
            } else {
                String temp = table[Character.getNumericValue(digitArray[item.length()])];
                for (int i = 0; i < temp.length(); i++) {
                    queue.add(item + temp.charAt(i));
                }
            }
        }

        return result;
    }
}
