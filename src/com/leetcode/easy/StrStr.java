package com.leetcode.easy;

public class StrStr {
	public static void main(String a[]) {
		System.out.println(strStr("hello", "ll"));
	}
	
	static int strStr(String haystack, String needle) {
		needle = needle.trim();
        if (needle.length() == 0) {
            return 0;
        }

        int index = -1;
        if (needle.length() <= haystack.length()) {
            int i = 0;
            int j = 0;
            for (int x = 0; x < haystack.length() && j < needle.length(); x++) {
                if (j == 0) {
                    x = i;
                }
                if (haystack.charAt(x) == needle.charAt(j)) {
                    if (index == -1) {
                        index = i;
                    }
                    j++;
                } else {
                    index = -1;
                    i++;
                    j = 0;
                }
            }
            if (j != needle.length()) {
                index = -1;
            }
        }

        return index;
	}
}
