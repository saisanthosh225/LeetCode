package com.leetcode.easy;

public class ClimbingStairs {
	public static void main(String a[]) {
		System.out.println(climbingStairs(6));
	}

	static int climbingStairs(int n) {
		return noOfWays(n);
	}
	
	static int noOfWays(int m) {
		int[] f = new int[m + 1];
		f[0] = 1;
		f[1] = 1;
		for (int i = 2; i <= m ; i++) {
			f[i] = f[i - 1] + f[i - 2];
		}
		
		return f[m];
	}
}
