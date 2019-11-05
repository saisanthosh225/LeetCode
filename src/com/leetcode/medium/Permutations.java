package com.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Permutations {
    public static void main(String a[]) {
        int[] nums = {1, 2, 3};
        System.out.println(permute(nums));
    }

    private static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> results = new ArrayList<>();
        getPermutation(0, nums, results);
        return results;
    }

    private static void getPermutation(int startIndex, int[] nums, List<List<Integer>> results) {
        if (startIndex >= nums.length) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) {
                result.add(nums[i]);
            }
            results.add(result);
        } else {
            for (int i = startIndex; i < nums.length; i++) {
                swap(nums, startIndex, i);
                getPermutation(startIndex + 1, nums, results);
                swap(nums, startIndex, i);
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
