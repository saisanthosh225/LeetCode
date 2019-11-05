package com.leetcode.amazon;

import java.util.HashMap;
import java.util.Map;

public class IntToRoman {
    public static void main(String a[]) {
        System.out.println(intToRoman(1994));
    }

    private static String intToRoman(int num) {
        if (num <= 0) {
            return null;
        }
        Map<Integer, String> romanMap = new HashMap<>();
        fillMap(romanMap);
        StringBuilder roman = new StringBuilder("");
        while(num > 0) {
            int quotient = 0;
            if (num >= 1000) {
                quotient = num/1000;
                num = num%1000;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(1000));
                }
            } else if (num >= 900) {
                quotient = num/900;
                num = num%900;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(900));
                }
            } else if (num >= 500) {
                quotient = num/500;
                num = num%500;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(500));
                }
            } else if (num >= 400) {
                quotient = num/400;
                num = num%400;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(400));
                }
            } else if (num >= 100) {
                quotient = num/100;
                num = num%100;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(100));
                }
            } else if (num >= 90) {
                quotient = num/90;
                num = num%90;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(90));
                }
            } else if (num >= 50) {
                quotient = num/50;
                num = num%50;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(50));
                }
            } else if (num >= 40) {
                quotient = num/40;
                num = num%40;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(40));
                }
            } else if (num >= 10) {
                quotient = num/10;
                num = num%10;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(10));
                }
            } else if (num >= 9) {
                quotient = num/9;
                num = num%9;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(9));
                }
            } else if (num >= 5) {
                quotient = num/5;
                num = num%5;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(5));
                }
            } else if (num >= 4) {
                quotient = num/4;
                num = num%4;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(4));
                }
            } else if (num >= 1) {
                quotient = num;
                num = num%1;
                for (int i = 0; i < quotient; i++) {
                    roman.append(romanMap.get(1));
                }
            }
        }

        return roman.toString();
    }

    private static void fillMap(Map<Integer, String> romanMap) {
        romanMap.put(1, "I");
        romanMap.put(5, "V");
        romanMap.put(10, "X");
        romanMap.put(50, "L");
        romanMap.put(100, "C");
        romanMap.put(500, "D");
        romanMap.put(1000, "M");
        romanMap.put(4, "IV");
        romanMap.put(9, "IX");
        romanMap.put(40, "XL");
        romanMap.put(90, "XC");
        romanMap.put(400, "CD");
        romanMap.put(900, "CM");
    }
}
