package com.leetcode.ctci.recursionAndDynamicProgramming;

import java.util.HashMap;
import java.util.Map;

public class RansomNote {
    public static void main(String a[]) {
        String magazine = "The quick brown fox jumps over the lazy dog";
        String ransom = "visa";
        ransomNote(magazine.toCharArray(), ransom.toCharArray());
    }

    public static void ransomNote(char[] magazine, char[] ransom){
        if (ransom.length > magazine.length) {
            System.out.println("No");
            return;
        }
        Map<Character, Integer> helper = new HashMap<>();
        for(char s : magazine){
            if (Character.isLetterOrDigit(s)) {
                if(!helper.containsKey(s)) {
                    helper.put(s, 1);
                } else {
                    helper.put(s, helper.get(s)+1);
                }
            }
        }
        for(char s : ransom){
            if(helper.containsKey(s) && helper.get(s) > 0){
                helper.put(s, helper.get(s)-1);
            }else{
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");
    }
}
