package com.leetcode.medium;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public static void main(String a[]) {
        int[] nums = {1, 2, 3};
        System.out.println(subsets(nums));
    }

    private static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> subsets = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return subsets;
        }
        getSubSets(0, nums, subset, subsets);
        return subsets;
    }

    private static void getSubSets(int index, int[] nums, List<Integer> subset, List<List<Integer>> subsets) {
        List<Integer> temp = new ArrayList<>();
        for (int i = 0; i < subset.size(); i++) {
            temp.add(subset.get(i));
        }
        subsets.add(temp);
        for (int i = index; i < nums.length; i++) {
            subset.add(nums[i]);
            getSubSets(i + 1, nums, subset, subsets);
            subset.remove(subset.size() - 1);
        }
    }
}
