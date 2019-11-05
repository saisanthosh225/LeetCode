package com.leetcode.easy;

public class Anagram {
	static int NO_OF_CHARS = 256;
	
	public static void main(String a[]) {
		System.out.println(anagram("anagram", "nagaram"));
	}
	
	static boolean anagram(String s, String t) {
		char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        
        int[] sCount = new int[NO_OF_CHARS];
        
        if (sArray.length != tArray.length) {
            return false;
        }
        
        for (int i = 0; i < sArray.length; i++) {
            sCount[sArray[i]]++;
            sCount[tArray[i]]--;
        }
        
        for (int i = 0; i < sCount.length; i++) {
            if(sCount[i] != 0) {
                return false;
            }
        }
        
        return true;
	}
}
