package com.leetcode.easy;

public class LongestCommonPrefix {
	public static void main(String a[]) {
		String[] strs = {"flower", "flow", "flight"};
		System.out.println(longestCommonPrefix(strs));
	}
	
	static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        
        int minLength = Integer.MAX_VALUE;
        for (int i = 0; i < strs.length; i++) {
            if (strs[i].length() < minLength) {
                minLength = strs[i].length();
            }
        }
        
        int low = 0;
        int high = minLength;
        String result = "";
        while(low <= high) {
            int mid = low + (high - low)/2;
            
            String prefix = strs[0].substring(0, mid);
            
            if (allStringsContainsPrefix(strs, prefix)) {
                result = prefix;
                low = mid + 1;
            }  else {
                high = mid - 1;
            }
        }
        
        return result;
    }
    
    static boolean allStringsContainsPrefix(String[] strs, String prefix) {
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].indexOf(prefix) == -1 || strs[i].indexOf(prefix) > 0 ) {
                return false;
            }
        }
        
        return true;
    }
}
