package com.leetcode.easy;

public class StringPalindrome {
	public static void main(String a[]) {
		System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
	}
	
	static boolean isPalindrome(String s) {
		if (s == null)
            return false;
        
        if (s.length() == 0)
            return true;
        
        s = s.toLowerCase();
        int firstIndex = 0;
        int lastIndex = s.length() - 1;
        
        while (firstIndex <= lastIndex) {
            char first = s.charAt(firstIndex);
            char last = s.charAt(lastIndex);
            
            if (!((first >= 'a' && first <= 'z') || (Character.getNumericValue(first) >= 0 && Character.getNumericValue(first) <= 9))) {
                firstIndex++;
            } else if (!((last >= 'a' && last <= 'z') || (Character.getNumericValue(last) >=0 && Character.getNumericValue(last) <= 9))) {
                lastIndex--;
            } else if (first == last) {
                firstIndex++;
                lastIndex--;
            } else {
                return false;
            }
        }
        return true;
    }
}
