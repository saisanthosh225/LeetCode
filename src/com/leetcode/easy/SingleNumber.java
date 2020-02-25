package com.leetcode.easy;

public class SingleNumber {
    public static void main(String a[]) {
        int[] nums = {1, 3, 1, -1, 3};
        System.out.println(singleNumber(nums));
    }

    private static int singleNumber(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        int result = 0;
        for (int i = 0; i < n; i++) {
            result^= nums[i];
        }

        return result;
    }
}
