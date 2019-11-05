package com.leetcode.medium;

public class IncreasingTriplet {
    public static void main(String[] args) {
        int[] a = {1,2,3,1,2,1};
        System.out.print(increasingTriplet(a));
    }

    private static boolean increasingTriplet(int[] nums) {
        int n = nums.length;
        int small = Integer.MAX_VALUE;
        int large = Integer.MAX_VALUE;
        int largeIndex = 0;
        int i = 0;
        while (i < n) {
            if (nums[i] <= small) {
                small = nums[i];
            } else if (nums[i] <= large) {
                large = nums[i];
                largeIndex = i;
            } else {
                break;
            }
            i++;
        }

        for (int j = 0; j < n; j++) {
            if (nums[j] > large && j > largeIndex) {
                return true;
            }
        }

        return false;
    }
}
