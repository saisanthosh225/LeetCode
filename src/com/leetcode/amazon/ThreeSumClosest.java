package com.leetcode.amazon;

import java.util.Arrays;
import java.util.HashSet;

public class ThreeSumClosest {
    public static void main(String a[]) {
        int[] nums = { 0,2,1,-3 };
        System.out.println(threeSumClosest(nums, 1));
    }

    private static int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        HashSet<String> set = new HashSet<>();
        int n = nums.length;
        int closeNumber = Integer.MAX_VALUE;
        for (int i = 0; i < n - 1; i++) {
            int l = i + 1;
            int r = n - 1;
            int x = nums[i];
            while (l < r) {
                int sum = nums[l] + nums[r] + x;
                if (Math.abs(sum - target) < closeNumber) {
                    closeNumber = Math.abs(sum - target);
                    l++;
                    r--;
                } else if (sum <= target) {
                    l++;
                } else {
                    r--;
                }
            }
        }

        return closeNumber;
    }
}
