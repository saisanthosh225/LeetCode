package com.leetcode.medium;

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public static void main(String a[]) {
        int[] arr = {1,3,6,7,9,4,10,5,6};
        System.out.println(longestIncreasingSubsequence(arr));
    }

    private static int longestIncreasingSubsequence(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        int[] count = new int[n];
        Arrays.fill(count, 1);

        int i = 1;
        while (i < n) {
            int j = 0;
            while (j < i) {
                if (nums[j] <= nums[i]) {
                    count[i] = Math.max(count[j] + 1, count[i]);
                }
                j++;
            }
            i++;
        }

        int max = count[0];
        for (int z = 1; z < n; z++) {
            if (count[z] > max) {
                max = count[z];
            }
        }
        return max;
    }
}
