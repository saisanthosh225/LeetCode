package com.leetcode.amazon;

import java.util.HashMap;
import java.util.Map;

public class RomanToInt {
    public static void main(String a[]) {
        System.out.println(romanToInt("MCMXCIV"));
    }

    private static int romanToInt(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }

        Map<Character, Integer> romanMap = new HashMap<>();
        fillMap(romanMap);
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (romanMap.containsKey(s.charAt(i))) {
                if (i + 1 < s.length() && romanMap.get(s.charAt(i)) < romanMap.get(s.charAt(i + 1))) {
                    result = result + (romanMap.get(s.charAt(i + 1)) - romanMap.get(s.charAt(i)));
                    i = i + 1;
                } else {
                    result = result + romanMap.get(s.charAt(i));
                }
            }
        }

        return result;
    }

    private static void fillMap(Map<Character, Integer> romanMap) {
        romanMap.put('I', 1);
        romanMap.put('V', 5);
        romanMap.put('X', 10);
        romanMap.put('L', 50);
        romanMap.put('C', 100);
        romanMap.put('D', 500);
        romanMap.put('M', 1000);
    }
}
