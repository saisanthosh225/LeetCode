package com.leetcode.medium;

import java.util.Arrays;

public class KthLarget {
    public static void main(String a[]) {
        int[] nums = { 3,2,1,5,6,4 };
        System.out.println(kthLargest(nums, 2));
    }

    private static int kthLargest(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        return nums[n - k];
    }
}
