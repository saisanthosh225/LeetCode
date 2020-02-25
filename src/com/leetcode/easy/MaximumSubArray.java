package com.leetcode.easy;

import java.util.Map;

public class MaximumSubArray {
	public static void main(String a[]) {
		int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
		System.out.println(maximumSumSubArray(nums));
        System.out.println(maxSubArray(nums));
        System.out.println(maxSubArray1(nums));
	}
	
	static int maximumSumSubArray(int[] nums) {
		if (nums.length == 0) {
            return 0;
        }
        int maxEnd = nums[0];
        int currentMax = nums[0];
        for (int i = 1; i < nums.length; i++) {
            maxEnd = Math.max(nums[i], maxEnd + nums[i]);
            currentMax = Math.max(maxEnd, currentMax);
        }
        
        return currentMax;
	}

    private static int maxSubArray(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        result[0] = nums[0];
        for (int i = 1; i < n; i++) {
            result[i] = Math.max(nums[i], result[i - 1] + nums[i]);
        }

        int max = result[0];
        for (int i = 1; i < n; i++) {
            max = Math.max(max, result[i]);
        }

        return max;
    }

    private static int maxSubArray1(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        result[0] = nums[0];
        for (int i = 1; i < n; i++) {
            result[i] = Math.max(nums[i], result[i - 1] + nums[i]);
        }

        int max = result[0];
        for (int i = 1; i < n; i++) {
            max = Math.max(max, result[i]);
        }

        return max;
    }
}
