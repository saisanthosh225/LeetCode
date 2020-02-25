package com.leetcode.medium;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class PartitionIntoKEqulSubSets {
    public static void main(String[] args) {
        int[] nums = {4,3,2,3,5,2,1};
        System.out.print(canPartitionKSubsets(nums, 4));
    }

    private static boolean canPartitionKSubsets(int[] nums, int k) {
        if (nums.length == 0 || k == 0) {
            return false;
        }

        int totalSum = Arrays.stream(nums).sum();
        if (totalSum % k != 0) {
            return false;
        }
        int sumPerBucket = totalSum / k;
        boolean[] used = new boolean[nums.length];

        return canPartition(0, nums, k, 0, sumPerBucket, new HashMap<String, Boolean>());
    }

    private static boolean canPartition(int start, int[] nums, int k, int currentBucketSum, int sumPerBucket, Map<String, Boolean> state) {
        String current = start + "" + currentBucketSum;
        if (k == 1) {
            return true;
        }

        if (state.containsKey(current)) {
            return state.get(current);
        }

        if (currentBucketSum == sumPerBucket) {
            return canPartition(start, nums, k - 1, 0, sumPerBucket, state);
        }

        if (currentBucketSum > sumPerBucket || start >= nums.length) {
            return false;
        }

        boolean found = canPartition(start + 1, nums, k, currentBucketSum + nums[start], sumPerBucket, state);
        state.put(current, found);
        return found;

    }
}
