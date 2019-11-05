package com.leetcode.easy;

public class MyAtoI {
	public static void main(String a[]) {
		System.out.println(myAtoI("-91283472332"));
	}
	
	static int myAtoI(String str) {
		if (str == null) {
            return 0;
        }
        
        str = str.trim();
        str = str.toLowerCase();
        if (str.length() == 0) {
            return 0;
        }
        
        boolean isNegativeNumber = false;
        int firstIndex = 0;
        char firstChar = str.charAt(firstIndex);
        if (firstChar == '-') {
            isNegativeNumber = true;
            firstIndex = 1;
        } else if (firstChar == '+') {
            firstIndex = 1;
        }
        
        long result = 0;
        for (int i = firstIndex; i < str.length(); i++) {
            Integer integralNumber = isValidIntegralNumber(str, i);
            if (integralNumber == null) {
                break;
            }
            
            result = result * 10 + integralNumber;
            if (isNegativeNumber) {
                result = -result;
                if (result < Integer.MIN_VALUE) {
                    return Integer.MIN_VALUE; 
                } else {
                    result = -result;
                }
            } else if (result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
        }
        
        if (isNegativeNumber) {
            return -(int)result;
        }
        
        return (int)result;
	}
	
	static Integer isValidIntegralNumber(String str, int firstIndex) {
        char firstChar = str.charAt(firstIndex);
        if (firstChar >= 'a' && firstChar <= 'z') {
            return null;   
        }
        
        if ((Character.getNumericValue(firstChar) >= 0 || Character.getNumericValue(firstChar) <= 9)) {
            return Character.getNumericValue(firstChar);
        }
        
        return null;
    }
}
