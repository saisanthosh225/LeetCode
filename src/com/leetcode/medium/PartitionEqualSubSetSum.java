package com.leetcode.medium;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class PartitionEqualSubSetSum {
    public static void main(String[] args) {
        int[] nums = {1,5,11,5};
        System.out.print(canPartition(nums));
    }

    private static boolean canPartition(int[] nums) {
        if (nums.length == 0) {
            return false;
        }

        int sum = Arrays.stream(nums).sum();
        if (sum % 2 != 0) {
            return false;
        }

        return canPartition(0, nums, 0, sum/2, new HashMap<String, Boolean>());
    }

    private static boolean canPartition(int start, int[] nums, int currentSubsetSum, int sumPerSubset, Map<String, Boolean> state) {
        String current = start + "" + currentSubsetSum;
        if (state.containsKey(current)) {
            return state.get(current);
        }

        if (currentSubsetSum == sumPerSubset) {
            return true;
        }

        if (currentSubsetSum > sumPerSubset || start >= nums.length) {
            return false;
        }

        boolean found = canPartition(start + 1, nums, currentSubsetSum, sumPerSubset, state) ||
                canPartition(start + 1, nums, currentSubsetSum + nums[start], sumPerSubset, state);
        state.put(current, found);
        return found;
    }
}
