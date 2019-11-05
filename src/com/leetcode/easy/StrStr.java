package com.leetcode.easy;

public class StrStr {
	public static void main(String a[]) {
		System.out.println(strStr("mississipi", "issip"));
	}
	
	static int strStr(String haystack, String needle) {
		needle = needle.trim();
        if (needle.length() == 0) {
            return 0;
        } else if (needle.length() > haystack.length()) {
            return -1;
        }
        
        return haystack.indexOf(needle);
	}
}
