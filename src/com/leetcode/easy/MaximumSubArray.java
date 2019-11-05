package com.leetcode.easy;

public class MaximumSubArray {
	public static void main(String a[]) {
		int[] nums = {-1};
		System.out.println(maximumSumSubArray(nums));
	}
	
	static int maximumSumSubArray(int[] nums) {
		if (nums.length == 0) {
            return 0;
        }
        int maxEnd = nums[0];
        int currentMax = nums[0];
        for (int i = 1; i < nums.length; i++) {
            maxEnd = maxEnd + nums[i];
            if(nums[i] > maxEnd) {
                maxEnd = nums[i];
            }
            
            if (maxEnd > currentMax) {
                currentMax = maxEnd;
            }
        }
        
        return currentMax;
	}
}
