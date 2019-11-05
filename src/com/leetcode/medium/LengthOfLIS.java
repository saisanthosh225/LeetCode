package com.leetcode.medium;

public class LengthOfLIS {
    public static void main(String a[]) {
        int[] nums = {10,9,2,5,3,7,101,18};
        System.out.println(lengthOfLIS(nums));
    }

    private static int lengthOfLIS(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }
        int[] count = new int[n];
        count[0] = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                count[i] = count[i - 1] + 1;
            } else {
                count[i] = count[i - 1];
            }
        }

        return count[0];
    }
}
