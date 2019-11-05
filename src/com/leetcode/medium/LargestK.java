package com.leetcode.medium;

import java.util.Arrays;

public class LargestK {
    public static void main(String a[]) {
        int[] nums = {1,1,2,-1,2,-1};
        System.out.println(largestK(nums));
    }

    private static int largestK(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        Arrays.sort(nums);
        int start = 0;
        int end = nums.length - 1;

        while (start < end && nums[start] < 0) {
            int mod = -nums[start];
            if (nums[start] + nums[end] == 0) {
                return nums[end];
            } else if (nums[end] < mod) {
                start++;
            } else {
                end--;
            }
        }

        return 0;
    }
}
