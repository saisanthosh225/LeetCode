package com.leetcode.easy;

public class PowerOfThree {
	public static void main(String a[]) {
		System.out.println(powerOfThree(243));
	}
	
	static boolean powerOfThree(int n) {
		if (n == 0) {
            return false;
        }
        double temp = Math.log(n)/Math.log(3);
        if (Math.floor(temp) == Math.ceil(temp)) {
            return true;
        }
        
        return false;
	}
}
