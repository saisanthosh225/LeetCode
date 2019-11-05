package com.leetcode.easy;

public class NoOfPrimes {
	public static void main(String a[]) {
		System.out.println(noOfPrimes(15));
	}
	
	static int noOfPrimes(int n) {
		boolean[] notAPrime = new boolean[n];
		int count = 0;
		for (int i =2; i < n; i++) {
			if (notAPrime[i] == false) {
				count++;
			}
			for (int j = 2; i*j < n; j++) {
				notAPrime[i*j] = true;
			}
		}
		return count;
	}
}
