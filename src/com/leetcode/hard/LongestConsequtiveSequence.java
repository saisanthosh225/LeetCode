package com.leetcode.hard;

public class LongestConsequtiveSequence {
    public static void main(String a[]) {
        int[] nums = {0, 0};
        System.out.println(longestConsecutive(nums));
    }

    private static int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return 1;
        }

        int i = 0;
        int j = n - 1;
        int currMax = 1;
        int res = 0;
        while (i < j) {
            if (Math.abs(nums[i] - nums[j]) >= n) {
                i++;
                currMax = 1;
            } else {
                j--;
                currMax++;
                if (currMax > res) {
                    res = currMax;
                }
            }
        }

        return res;
    }
}
