package com.leetcode.medium;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HackerRank {
    public static void main(String a[]) {
        Integer[] nums = {1,2};
        List<Integer> numsList = Arrays.asList(nums);
        System.out.println(segment(2, numsList));
    }

    private static int segment(int x, List<Integer> nums) {
        List<List<Integer>> subsets = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        if (nums == null || nums.size() == 0) {
            return 0;
        }
        if (nums.size() == 1) {
            return nums.get(0);
        }
        List<Integer> minValuesList;
        if (x == 1) {
            getSingleSubSets(nums, subsets);
            return getPriceForSingleSubsets(subsets);
        }

        getSubSets(0, nums, subset, subsets, x);
        minValuesList = getMinimumValuesList(subsets);
        return getPrice(minValuesList);
    }

    private static void getSingleSubSets(List<Integer> nums, List<List<Integer>> subsets) {
        for (int i = 0; i < nums.size(); i++) {
            subsets.add(Arrays.asList(nums.get(i)));
        }
    }

    private static void getSubSets(int index, List<Integer> nums, List<Integer> subset, List<List<Integer>> subsets, int x) {
        List<Integer> temp = new ArrayList<>();
        for (int i = 0; i < subset.size(); i++) {
            temp.add(subset.get(i));
        }
        if (temp.size() > 0) {
            subsets.add(temp);
        }
        if (index >= nums.size() - 1) {
            return;
        }
        int i = index;
        int counter = 0;
        subset = new ArrayList<>();
        while (i < nums.size() && counter < x) {
            subset.add(nums.get(i));
            i++;
            counter++;
        }
        getSubSets(i - 1, nums, subset, subsets, x);
    }

    private static List<Integer> getMinimumValuesList(List<List<Integer>> subsets) {
        List<Integer> minValuesList = new ArrayList<>();
        for (int i = 0; i < subsets.size(); i++) {
            List<Integer> current = subsets.get(i);
            if (current.get(0) < current.get(1)) {
                minValuesList.add(current.get(0));
            } else {
                minValuesList.add(current.get(1));
            }
        }
        return minValuesList;
    }

    private static int getPriceForSingleSubsets(List<List<Integer>> subsets) {
        int max = subsets.get(0).get(0);
        for (int i = 1; i < subsets.size(); i++) {
            if (subsets.get(i).get(0) > max) {
                max = subsets.get(i).get(0);
            }
        }
        return max;
    }

    private static Integer getPrice(List<Integer> minValuesList) {
        int max = minValuesList.get(0);
        for (int i = 1; i < minValuesList.size(); i++) {
            if (minValuesList.get(i) > max) {
                max = minValuesList.get(i);
            }
        }
        return max;
    }
 }
