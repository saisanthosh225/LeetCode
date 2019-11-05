package com.leetcode.easy;

public class VersionControl {
	public static void main(String a[]) {
		firstBadVersion(2126753390);
	}
	
	static int firstBadVersion(int n) { 
        return findBadVersion(0, n -1, 0); 
    }
	
	static int findBadVersion(int beginIndex, int endIndex, int result) {
        if (beginIndex > endIndex) {
            return result;
        }
        int midIndex = beginIndex + (endIndex - beginIndex)/2;
        if (isBadVersion(midIndex)) {
            result = findBadVersion(beginIndex, midIndex - 1, midIndex);
        } else {
            result = findBadVersion(midIndex + 1, endIndex, midIndex + 1);
        }
        
        return result;
    }
	
	static boolean isBadVersion(int version) {
		if (version == 1702766719) {
			return true;
		}
		
		return false;
	}
	
}
